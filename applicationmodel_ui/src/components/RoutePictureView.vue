<template> 


    <div>
        <div class="row card-container">
            <div class="col route-card" v-for="route in routes" :key="route.routeId">
                <div class="route-info">
                
                         <div class="route-image">
                            <img :src="require('@/assets/a01.png')" alt="Route image" class="route-img" />
                        </div>

        		<div class="route-name"><a :href="'#route/' +  route.routeId"  target="_blank" class="route-link">{{ route.startLocation }}</a></div>
		  	        		<div class="route-detail">{{ route.endLocation }}</div>
	        		<div class="route-detail">{{ route.distance }}</div>
	        		<div class="route-detail">{{ route.price }}</div>
	  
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
        routes: Array,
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

.route-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.route-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.route-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.route-info {
    margin-top: 0px;
}

.route-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.route-details p {
    margin-top: 0px;
    text-align: left;
}

.route-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.route-image {
	height: 200px;

}

.route-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
