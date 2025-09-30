<template> 


    <div>
        <div class="row card-container">
            <div class="col assignedTo-card" v-for="assignedTo in assignedTos" :key="assignedTo.assignedToId">
                <div class="assignedTo-info">
                
                         <div class="assignedTo-image">
                            <img :src="require('@/assets/a01.png')" alt="AssignedTo image" class="assignedTo-img" />
                        </div>

        		<div class="assignedTo-name"><a :href="'#assignedTo/' +  assignedTo.assignedToId"  target="_blank" class="assignedTo-link">{{ assignedTo.assignmentDate }}</a></div>
		  	  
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
        assignedTos: Array,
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

.assignedTo-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.assignedTo-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.assignedTo-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.assignedTo-info {
    margin-top: 0px;
}

.assignedTo-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.assignedTo-details p {
    margin-top: 0px;
    text-align: left;
}

.assignedTo-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.assignedTo-image {
	height: 200px;

}

.assignedTo-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
