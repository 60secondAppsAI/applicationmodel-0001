
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Assigned Tos</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAssignedTos = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAssignedTos">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add AssignedTo</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AssignedToId" type="text" placeholder="Enter AssignedToId" v-model="assignedToToAdd.assignedToId"></base-input>
  <base-input label="AssignmentDate" type="text" placeholder="Enter AssignmentDate" v-model="assignedToToAdd.assignmentDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">AssignedTos</span>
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
            <a-table :columns="columnsBound" :data-source="assignedTos" :row-key="record => record.AssignedToId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="assignedToId" slot-scope="dataIndex">
	              	<router-link  :to="`/assignedTo/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <AssignedToPictureView :assignedTos="assignedTos" />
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
import AssignedToService from "../services/AssignedToService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AssignedToPictureView from './AssignedToPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const assignedTosColumns = [
  "assignedToId",
  "assignedToId"
]

export default {
  props: {
    assignedTos: {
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
    AssignedToPictureView
  },

  data() {
    return {
      modalAssignedTos: false,
        isTableView: false,

      columns: [
        {
          title: 'Assigned To Id',
		dataIndex: 'assignedToId',
          visible: true,
          scopedSlots: { customRender: 'assignedToId' },
          sorter: true
          //sorter: (a, b) => a.assignedToId - b.assignedToId,
          //sorter: (a, b) => a.assignedToId.localeCompare(b.assignedToId),
        },
        {
          title: 'Assignment Date',
		dataIndex: 'assignmentDate',
          visible: true,
          scopedSlots: { customRender: 'assignmentDate' },
          sorter: true
          //sorter: (a, b) => a.assignmentDate - b.assignmentDate,
          //sorter: (a, b) => a.assignmentDate.localeCompare(b.assignmentDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} assignedTos`,
			},

			assignedTos: [],
			assignedToToAdd: {},

			assignedTosTable: {
				columns: [...assignedTosColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'assignedToId',           // Column to sort by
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
			this.$root.$emit('searchQueryForAssignedTosChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderAssignedTosTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let assignedTosTableData = [];
			for (let i = 0; i < this.assignedTos.length; i++) {
				assignedTosTableData.push({
					id: i,
					assignedToId: this.assignedTos[i].assignedToId,
					assignedToId: this.assignedTos[i].assignedToId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-assigned-tos', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalAssignedTos = false;
	
	      const currentDate = new Date().getTime();
	      this.assignedToToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.assignedToToAdd);
	      console.log(jsonData);
	      
	      const res = await AssignedToService.addAssignedTo(jsonData);
	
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
	    this.renderAssignedTosTable();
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

.assignedTo-link {
	color: #11ba81;
}

</style>
