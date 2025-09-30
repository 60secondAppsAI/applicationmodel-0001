
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Approved Bys</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalApprovedBys = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalApprovedBys">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add ApprovedBy</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ApprovedById" type="text" placeholder="Enter ApprovedById" v-model="approvedByToAdd.approvedById"></base-input>
  <base-input label="ApprovalDate" type="text" placeholder="Enter ApprovalDate" v-model="approvedByToAdd.approvalDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">ApprovedBys</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="approvedBys" :row-key="record => record.ApprovedById" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="approvedById" slot-scope="dataIndex">
	              	<router-link  :to="`/approvedBy/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <ApprovedByPictureView :approvedBys="approvedBys" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import ApprovedByService from "../services/ApprovedByService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ApprovedByPictureView from './ApprovedByPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const approvedBysColumns = [
  "approvedById",
  "approvedById"
]

export default {
  props: {
    approvedBys: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    ApprovedByPictureView
  },

  data() {
    return {
      modalApprovedBys: false,
        isTableView: false,

      columns: [
        {
          title: 'Approved By Id',
		dataIndex: 'approvedById',
          visible: true,
          scopedSlots: { customRender: 'approvedById' },
          sorter: true
          //sorter: (a, b) => a.approvedById - b.approvedById,
          //sorter: (a, b) => a.approvedById.localeCompare(b.approvedById),
        },
        {
          title: 'Approval Date',
		dataIndex: 'approvalDate',
          visible: true,
          scopedSlots: { customRender: 'approvalDate' },
          sorter: true
          //sorter: (a, b) => a.approvalDate - b.approvalDate,
          //sorter: (a, b) => a.approvalDate.localeCompare(b.approvalDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} approvedBys`,
			},

			approvedBys: [],
			approvedByToAdd: {},

			approvedBysTable: {
				columns: [...approvedBysColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'approvedById',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForApprovedBysChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderApprovedBysTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let approvedBysTableData = [];
			for (let i = 0; i < this.approvedBys.length; i++) {
				approvedBysTableData.push({
					id: i,
					approvedById: this.approvedBys[i].approvedById,
					approvedById: this.approvedBys[i].approvedById,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-approved-bys', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToBusDetail(id) {
	      this.$router.push({ name: 'BusDetail', params: { busId: id.toString() }})
	    },
	    routingToDriverDetail(id) {
	      this.$router.push({ name: 'DriverDetail', params: { driverId: id.toString() }})
	    },
	    routingToRouteDetail(id) {
	      this.$router.push({ name: 'RouteDetail', params: { routeId: id.toString() }})
	    },
	    routingToQuoteDetail(id) {
	      this.$router.push({ name: 'QuoteDetail', params: { quoteId: id.toString() }})
	    },
	    routingToReservationDetail(id) {
	      this.$router.push({ name: 'ReservationDetail', params: { reservationId: id.toString() }})
	    },
	    routingToAssignmentDetail(id) {
	      this.$router.push({ name: 'AssignmentDetail', params: { assignmentId: id.toString() }})
	    },
	    routingToDriverAssignmentDetail(id) {
	      this.$router.push({ name: 'DriverAssignmentDetail', params: { driverAssignmentId: id.toString() }})
	    },
	    routingToBusAssignmentDetail(id) {
	      this.$router.push({ name: 'BusAssignmentDetail', params: { busAssignmentId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToCommentDetail(id) {
	      this.$router.push({ name: 'CommentDetail', params: { commentId: id.toString() }})
	    },
	    routingToRequestedByDetail(id) {
	      this.$router.push({ name: 'RequestedByDetail', params: { requestedById: id.toString() }})
	    },
	    routingToAssignedToDetail(id) {
	      this.$router.push({ name: 'AssignedToDetail', params: { assignedToId: id.toString() }})
	    },
	    routingToApprovedByDetail(id) {
	      this.$router.push({ name: 'ApprovedByDetail', params: { approvedById: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToIssueDetail(id) {
	      this.$router.push({ name: 'IssueDetail', params: { issueId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalApprovedBys = false;
	
	      const currentDate = new Date().getTime();
	      this.approvedByToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.approvedByToAdd);
	      console.log(jsonData);
	      
	      const res = await ApprovedByService.addApprovedBy(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderApprovedBysTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.approvedBy-link {
	color: #11ba81;
}

</style>
