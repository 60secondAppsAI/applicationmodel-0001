<template> 


    <div>
        <div class="row card-container">
            <div class="col quote-card" v-for="quote in quotes" :key="quote.quoteId">
                <div class="quote-info">
                
                         <div class="quote-image">
                            <img :src="require('@/assets/a01.png')" alt="Quote image" class="quote-img" />
                        </div>

        		<div class="quote-name"><a :href="'#quote/' +  quote.quoteId"  target="_blank" class="quote-link">{{ quote.departureDate }}</a></div>
		  	        		<div class="quote-detail">{{ quote.price }}</div>
	  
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
        quotes: Array,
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

.quote-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.quote-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.quote-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.quote-info {
    margin-top: 0px;
}

.quote-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.quote-details p {
    margin-top: 0px;
    text-align: left;
}

.quote-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.quote-image {
	height: 200px;

}

.quote-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
