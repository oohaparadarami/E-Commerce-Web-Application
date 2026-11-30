let buttons=document.querySelectorAll(".cart");
let cartcount=0
let cartdisplay=document.getElementById("cartcount");
let searchinput=document.getElementById("search");
let products=document.querySelectorAll(".Product-card");
let offers=document.querySelectorAll(".newoffers");
let offerscontainer=document.querySelector(".offers");
let categories=document.querySelectorAll(".Categories button");
let sortingoptions=document.querySelector(".sortingproducts");
let prices=document.querySelectorAll(".price");
let currentoffer=0;
let cart=[];
let carticon=document.querySelector("#cart");

//sorting operations
console.log(sortingoptions);
/*function priceconvert(){
    //below line give result in nodelist form
            let price=document.querySelectorAll(".price");
            //below line convert that nodelist into arraylist form
            let Arrayprices=Array.from(price);
            let Arrayofcleanedprices=[];
            Arrayprices.forEach(function(Arrayprice){
                //In array of prices  we ar removing "," and "/-" to sort them.
                let pricewithoutcomma=Arrayprice.textContent.replace(",","");
                let cleanprice=pricewithoutcomma.replace("/-","");
                //converting text to integer numbers
                let numericprice=parseInt(cleanprice);
                console.log(numericprice);
                //after cleaning we are storing in an array
                Arrayofcleanedprices.push(numericprice);
                //arranging them in high to low 
               
});
    return Arrayofcleanedprices;
}*/

sortingoptions.addEventListener("change",function(){
    let selectedsortoption=sortingoptions.value.toLowerCase();
    let ProductArray=Array.from(products);
    console.log(ProductArray);
    switch (selectedsortoption)
     {
        case "hightolow":
            console.log("High to low");
            ProductArray.sort(function(a,b){
                let A=parseInt(a.querySelector(".price").textContent.replace(/\D/g,""));
                let B=parseInt(b.querySelector(".price").textContent.replace(/\D/g,""));
                return B-A;
              
            });
            
            break;

        case "lowtohigh":
            console.log("High to low");
            ProductArray.sort(function(a,b){
                let A=parseInt(a.querySelector(".price").textContent.replace(/\D/g,""));
                let B=parseInt(b.querySelector(".price").textContent.replace(/\D/g,""));
                return A-B;
              
            });
            
            break;
        case "atoz":
            break;
        case "ztoa":
            break;
        default:
            break;
    }
    let productcontainer=products[0].parentElement;
    ProductArray.forEach(function(product){
        productcontainer.appendChild(product);
    });
});


// Categories selection and displaying only that particular category.
categories.forEach(function(button){
    button.addEventListener("click",function(){
        let selectedcategory=button.dataset.category;
        products.forEach(function(product){
            let productcategory=product.dataset.category;
            if (selectedcategory==productcategory || selectedcategory=="All")  {
                product.style.display="";
            }
            else{
                product.style.display="none";
            }
        });
    });
});


//sliding of offer cards functionality
setInterval(() => {
    if (currentoffer < offers.length-1)
        {
        currentoffer++;
        }
    else{
        currentoffer=0;
        }
    offerscontainer.style.transform=`translateX(-${currentoffer*100}%)`;
}, 2000);

// Cart count increasing 
buttons.forEach(function(button){
    button.addEventListener("click",function(){
        cartcount++;
        console.log(cartcount)
        cartdisplay.textContent=cartcount;
    })
})
//Adding product to the cart
products.forEach(function(product) {
    
    let button=product.querySelector(".cart");
    button.addEventListener("click",function(){
        let product_name=product.querySelector("h3").textContent;
        let pricetext=product.querySelector(".price").textContent;
        let product_price=Number(pricetext.replace(/[^\d]/g, ""));
        let cartitem={name:product_name,price:product_price,quantity:1};
        let existingItem=cart.find(function(item){
            return item.name===product_name;
        });
        if(existingItem){
            existingItem.quantity++;
        }
        else{
            cart.push(cartitem);
        }
       
        console.log(cart);
        localStorage.setItem("cart",JSON.stringify(cart));
        console.log(localStorage.getItem("cart"))
     });
    
}); 
//Displaying the products in the cart by connecting HTML
function display_cart(){
    let cartproducts="";
    let total=0;
    if (cart.length===0){
        console.log("cart is empty!!")
        }
    else{
        cart.forEach(function(item,index){
            let item_name=item.name;
            let item_price=item.price;
            let item_quantity=item.quantity;
            total+=item_price * item_quantity;
            cartproducts+=`<div class="cart-item">
            <h3>${item_name}</h3>
            <p>Price:${item_price}</p>
            <div class="quantity-controls">
            <button data-action="decrease" data-index=${index}>-</button><span><p>Quantity:${item_quantity}</p><span>
            <button data-action="increase" data-index=${index}>+</button></div>
            </div>`;
            
        });
        cartproducts+=`<div id="price"><h2>Total Price: ${total}/-</h2></div>`;
        document.querySelector(".cart-items").innerHTML=cartproducts;
        localStorage.setItem("totalAmount",total);
        }
}
//displaying items after clicking cart icon
carticon.addEventListener("click",function(){
    display_cart();
});
//Increase and Decrease functionality of quantity +,- buttons
document.querySelector(".cart-items").addEventListener("click",function(event){
    let button=event.target;
    let action=button.dataset.action;
    let index=Number(button.dataset.index);
    if(action==="increase"){
        cart[index].quantity++;
    }
    display_cart();
    if(action==="decrease"){
        if(cart[index].quantity===0){
            cart[index].quantity=0;
        }
        else{
            cart[index].quantity--;
        }
    }
    display_cart();
});
//search option functionality in the top right.
searchinput.addEventListener("input",function(){
    let searchtext=searchinput.value.toLowerCase();
    console.log(searchtext);
    console.log(products);
    products.forEach(function(product){
        let productname=product.querySelector("h3").textContent.toLowerCase();
        console.log(productname);
        if(productname.includes(searchtext)){
            product.style.display="";
        }
        else{
            product.style.display="none";
        }
    });
});

function gotocheckoutpage(){
    window.location.href="./checkoutpage.html";

}
