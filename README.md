# Record Shop

An online record store with a Java Spring Boot API, a MySQL database and a web front end.

## Features

- Browse products and filter by category, price and genre
- Log in to your account
- View and update your profile
- Add records to your shopping cart, change quantities and clear the cart
- Check out to turn your cart into an order

## How to run it

1. Run the database script in MySQL Workbench to create the `recordshop` database
2. Open the backend project in IntelliJ
3. If your MySQL password is not `password`, set the `DB_PASSWORD` environment variable
4. Run `ECommerceApplication`
5. Open the `capstone-client-recordshop` folder in IntelliJ
6. Open `index.html` in the browser using IntelliJ's browser icon
7. On the home screen
    - "Home" View and filter products
    - "login" Log in to your account
8. After logging in
    - "Profile" View and update your profile
    - "View Cart" View your cart
    - "logout" Log out
9. On the Cart screen
    - "Clear" Empty the cart
    - "Checkout" Place your order


## Interesting Code

```java
@PostMapping()
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        Category saved = categoryService.create(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
```
```java
@GetMapping
    public Profile getProfile(Principal principal) {
        Profile profile = profileService.getByUserId(getUserId(principal));
        if (profile == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return profile;
    }
```
```java
@PutMapping("products/{productId}")
    public ShoppingCart updateProduct(@PathVariable int productId, @RequestBody ShoppingCartItem item, Principal principal) {
        int userId = getUserId(principal);
        ShoppingCart cart = shoppingCartService.getByUserId(userId);
        if (!cart.getItems().containsKey(productId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        shoppingCartService.updateQuantity(userId, productId, item.getQuantity());
        return shoppingCartService.getByUserId(userId);
    }
```

## Screenshots
![Record Shop Home Page](images/record-shop-home.png)
![Record Shop CDs Filter](images/record-shop-cds.png)
![Record Shop Accessories and Minimum Price Filter](images/record-shop-accessories-and-minprice.png)
![Record Shop Cart](images/record-shop-cart.png)
![Record Shop Checkout](images/record-shop-checkout.png)
![Record Shop Profile](images/record-shop-profile.png)