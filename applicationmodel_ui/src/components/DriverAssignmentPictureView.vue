<template> 


    <div>
        <div class="row card-container">
            <div class="col driverAssignment-card" v-for="driverAssignment in driverAssignments" :key="driverAssignment.driverAssignmentId">
                <div class="driverAssignment-info">
                
                         <div class="driverAssignment-image">
                            <img :src="require('@/assets/a01.png')" alt="DriverAssignment image" class="driverAssignment-img" />
                        </div>

  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        driverAssignments: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.driverAssignment-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.driverAssignment-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.driverAssignment-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.driverAssignment-info {
    margin-top: 0px;
}

.driverAssignment-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.driverAssignment-details p {
    margin-top: 0px;
    text-align: left;
}

.driverAssignment-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.driverAssignment-image {
	height: 200px;

}

.driverAssignment-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
