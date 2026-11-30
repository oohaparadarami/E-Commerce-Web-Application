
//Checkout page operations 
document.querySelector("#checkoutform").addEventListener("submit",function(event){
    event.preventDefault();
    alert("order placed succesfully!!!!");
    localStorage.removeItem("cart");
    localStorage.removeItem("totalAmount");
    this.reset();
})
//Adding the products to checkout page
let savedcart=JSON.parse(localStorage.getItem("cart"))||[];
let amount=Number(localStorage.getItem("totalAmount"))||0;
console.log(savedcart);
console.log(amount);
let checkedoutitems=document.querySelector("#checkout-items");
checkedoutitems.innerHTML=" ";
savedcart.forEach(function(item){
    checkedoutitems.innerHTML+=`<p>${item.name}-${item.price} x ${item.quantity} </p>`;
});
checkedoutitems.innerHTML+=`<h3>Total Amount:${amount}</h3>`;