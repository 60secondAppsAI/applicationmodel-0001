<template> 


    <div>
        <div class="row card-container">
            <div class="col bus-card" v-for="bus in buss" :key="bus.busId">
                <div class="bus-info">
                
                         <div class="bus-image">
                            <img :src="require('@/assets/a01.png')" alt="Bus image" class="bus-img" />
                        </div>

        		<div class="bus-name"><a :href="'#bus/' +  bus.busId"  target="_blank" class="bus-link">{{ bus.licensePlate }}</a></div>
		  	        		<div class="bus-detail">{{ bus.model }}</div>
	        		<div class="bus-detail">{{ bus.seats }}</div>
	  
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
        buss: Array,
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

.bus-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.bus-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.bus-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.bus-info {
    margin-top: 0px;
}

.bus-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.bus-details p {
    margin-top: 0px;
    text-align: left;
}

.bus-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.bus-image {
	height: 200px;

}

.bus-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
