1. install IDE for write a code 
2. install node.js and npm packege for run angular cli
3. install angular cli for frontend 
4. install tailwind css for styling
5. install java jdk  for run jave code
6. Download Spring Boot Starter from [https://start.spring.io/]
7. add some dependancy like spring web api for create a api  
8. now start create a project 
9. starting create a frontend angular and tailwind css

## Angular Concepts with Practical Examples

### 1. `*ngFor` to Display Array of Objects

```html
<ul>
  <li *ngFor="let user of users">{{ user.name }}</li>
</ul>
```

**Purpose**: Iterates over an array and displays values.

### 2. `trackBy` Function in `*ngFor`

```html
<li *ngFor="let item of items; trackBy: trackById">{{ item.name }}</li>
```

```ts
trackById(index: number, item: any): number { return item.id; }
```

**Purpose**: Optimizes rendering by identifying unique items.

### 3. `ngForOf` Directive

Used under the hood in `*ngFor`. No need to import directly.

### 4. Pass Data to Child Component

```html
<!-- parent.component.html -->
<app-child [data]="parentData"></app-child>
```

```ts
@Input() data: any;
```

### 5. Pass Data to Parent from Child

```html
<!-- child.component.ts -->
@Output() notifyParent = new EventEmitter<string>();
this.notifyParent.emit("message");
```

```html
<app-child (notifyParent)="receiveMsg($event)"></app-child>
```

### 6. `routerLinkActive`

```html
<a routerLink="/home" routerLinkActive="active">Home</a>
```

Adds class when route is active.

### 7. `pathMatch` in Routing

```ts
{ path: '', redirectTo: 'home', pathMatch: 'full' }
```

Ensures full path match for redirection.

### 8. Wildcard Route for 404

```ts
{ path: '**', component: NotFoundComponent }
```

Catches undefined routes.

### 9. Nested Routing

```ts
{
  path: 'admin',
  component: AdminComponent,
  children: [
    { path: 'dashboard', component: DashboardComponent }
  ]
}
```

### 10. Route Parameters - Snapshot

```ts
const id = this.route.snapshot.paramMap.get('id');
```

### 11. Route Parameters - Subscribe

```ts
this.route.params.subscribe(params => console.log(params['id']));
```

### 12. Query Parameters & Fragments

```ts
this.router.navigate(['/path'], { queryParams: { name: 'john' }, fragment: 'section1' });
```

### 13. Preserve & Merge queryParamsHandling

```ts
this.router.navigate([], {
  relativeTo: this.route,
  queryParams: { page: 2 },
  queryParamsHandling: 'merge'
});
```

### 14. Angular Lifecycle Hooks

* `ngOnInit`, `ngOnChanges`, `ngOnDestroy`, `ngAfterViewInit` etc.
  Used for component state and DOM control.

### 15. Route Guards

* **CanActivate**: Prevent route load based on condition
* **CanActivateChild**: Guard child routes
* **CanDeactivate**: Prevent navigating away

```ts
canActivate(): boolean {
  return this.authService.isAuthenticated();
}
```

### 16. Dynamic Component

Used with `ViewContainerRef` and `ComponentFactoryResolver`.

### 17. Lazy Loading

```ts
{ path: 'admin', loadChildren: () => import('./admin/admin.routes').then(m => m.AdminRoutes) }
```

### 18. Angular Encapsulation & Interaction

* Emulated, None, ShadowDom styles
* Component interaction with `@Input()`/`@Output()`

### 19. JSON Server Setup

```bash
npm install -g json-server
json-server --watch db.json
```

Mock REST API for Angular.

### 20. HTTP Communication

```ts
this.http.get<Product[]>('/api/products').subscribe(...);
```

### 21. RxJS Core Concepts

* **Observable**, **Subject**, **Operators**
* `.subscribe()`, `.pipe(map, filter)`
* `zip()` for combining observables

### 22. In-Memory Web API

Simulates backend with fake data during dev.

### 23. Async/Await vs Observable

* Async is Promise-based
* Observable is more powerful with streams

### 24. Angular Pipes

```html
{{ price | currency:'INR' }}
```

### 25. Directives

* Built-in: `ngIf`, `ngFor`, `ngClass`
* Custom Directives using `@Directive`

### 26. Zone Pollution

Caused by non-Angular event handlers. Optimize using `runOutsideAngular()`.

### 27. Reactive Forms

```ts
form = new FormGroup({ name: new FormControl('', Validators.required) });
```

### 28. Form Validation

* `Validators.required`, `Validators.pattern`, custom validators

### 29. Angular Material

```bash
ng add @angular/material
```

Use prebuilt components like dialogs, buttons.

### 30. Interceptors

Modify HTTP requests globally (e.g., add JWT token)

### 31. Angular Signals

Track state reactively without `RxJS`

```ts
const count = signal(0);
```

### 32. Effects & Equality

Trigger side-effects, custom equality with `computed(() => ..., { equal: myComparer })`

### 33. ng-template & ng-container

* `ng-template` is a placeholder
* `ng-container` doesn’t render in DOM

### 34. FormArray Example

```ts
new FormArray([new FormControl('')])
```

### 35. RxJS Operators: `filter`, `map`, `zip`

```ts
obs.pipe(filter(x => x > 10), map(x => x * 2))
```

```ts
zip(obs1, obs2).subscribe(([a, b]) => ...)
```

		

now i have create a backend 

 in my spring folder 
1. first file is pom.xml in my pom.xml is use to add various dependancy like spring web api , my sql driver 

2. appication.yml file is used to the configuration of database connection , session , file , mail so on


## Spring Boot API Concepts with Practical Examples

### 1. Controller

* **Purpose**: Controller is the starting point of an API. It handles incoming HTTP requests and delegates them to the service layer.
* **Example**:

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping
    public List<Product> getAll() {
        return service.getAllActive();
    }

    @PostMapping
    public Product save(@RequestBody Product p) {
        return service.save(p);
    }
}
```

### 2. Service

* **Purpose**: Contains business logic. It acts as an intermediate between the controller and repository.
* **Example**:

```java
@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public List<Product> getAllActive() {
        return repo.findByIsActiveTrue();
    }

    public Product save(Product p) {
        return repo.save(p);
    }
}
```

### 3. Repository

* **Purpose**: Directly interacts with the database. Extends Spring Data JPA interfaces to perform CRUD operations.
* **Example**:

```java
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByIsActiveTrue();
}
```

### 4. Model (Entity)

* **Purpose**: Represents the database table in Java.
* **Example**:

```java
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    private Boolean isActive;
    // Getters & Setters
}
```

### 5. DTO (Data Transfer Object)

* **Purpose**: Transfers only required data between client and server without exposing full entity.
* **Example**:

```java
public class ProductDTO {
    private String name;
    private Double price;
    // Constructor, Getters, Setters
}
```

### 6. Exception Handling

* **Purpose**: Handles errors gracefully and sends proper error messages.
* **Example**:

```java
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}
```

### 7. Application Properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dbname
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 8. CORS Configuration

```java
@Configuration
public class WebConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("http://localhost:4200");
            }
        };
    }
}
```

### 9. Common Annotations

* `@RestController` – Used to create REST APIs
* `@Service` – Marks a class as a service provider
* `@Repository` – Marks class for database interaction
* `@Autowired` – Dependency injection
* `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` – To define API routes

### 10. Testing with Postman

* Test all routes with JSON body
* Use headers for authorization (if using JWT)

### 11. Database Integration

* MySQL is commonly used
* Setup in application.properties
* Use JPA for object-relational mapping

### 11. Use Collection Fremwork

 1. List<T>
    -> Return list of objects from API
 2. Set<T> 
    -> Store unique items like roles/tags
 3. Map<K, V>
    -> Represent key-value pairs (e.g., settings)
 4. Collectors
    -> Grouping or filtering using Stream API



