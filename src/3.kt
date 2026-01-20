fun main(){
    val previousPurchaseAmount = 12000
    val discount = 100
    val discountStart1000 = 1000
    val discountStart10000 = 10000
    val newPurchaseAmount = 23781
    var totalPrice = 0
    var musicLover = false

    if (previousPurchaseAmount > discountStart10000){
        totalPrice = (newPurchaseAmount * 95) / 100
    }else if (previousPurchaseAmount > discountStart1000){
        totalPrice = newPurchaseAmount - discount
    }else {
        totalPrice = newPurchaseAmount
    }
    if (musicLover) {
        totalPrice = (totalPrice / 100) * 99
    }
    println("Итоговая стоимость: $totalPrice")
}
