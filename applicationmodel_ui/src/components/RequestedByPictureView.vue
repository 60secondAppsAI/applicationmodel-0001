<template> 


    <div>
        <div class="row card-container">
            <div class="col requestedBy-card" v-for="requestedBy in requestedBys" :key="requestedBy.requestedById">
                <div class="requestedBy-info">
                
                         <div class="requestedBy-image">
                            <img :src="require('@/assets/a01.png')" alt="RequestedBy image" class="requestedBy-img" />
                        </div>

        		<div class="requestedBy-name"><a :href="'#requestedBy/' +  requestedBy.requestedById"  target="_blank" class="requestedBy-link">{{ requestedBy.requestDate }}</a></div>
		  	  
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
        requestedBys: Array,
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

.requestedBy-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.requestedBy-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.requestedBy-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.requestedBy-info {
    margin-top: 0px;
}

.requestedBy-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.requestedBy-details p {
    margin-top: 0px;
    text-align: left;
}

.requestedBy-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.requestedBy-image {
	height: 200px;

}

.requestedBy-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
