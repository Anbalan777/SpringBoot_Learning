# AOP (Aspect-Oriented Programming)

> 💡 AOP is a programming approach used to separate cross-cutting concerns from business logic.

**Cross-cutting concerns** are common tasks that are needed in many parts of an application but are not part of the main business logic.

For example, in your FitBite project:

- **Business logic:** Save food, place an order, calculate the total.
- **Cross-cutting concerns:** Log method execution, measure execution time, record audit details.

## Advice

**Advice** = A method inside an Aspect class that contains the action to execute.

The method inside an Aspect class is the advice. The Pointcut decides when that method should execute.

## Aspect

**Definition:** An Aspect is a class that groups related cross-cutting logic, such as logging, security, transaction management, and exception handling.

**In simple terms:** Aspect = Class that contains Advice and Pointcut definitions.

## Types of Aspect Implementation in Spring AOP

1. **Annotation-based:** Uses `@Aspect`, `@Before`, `@After`, etc. (Most commonly used).
2. **XML-based:** Configures Aspect and Advice using XML.

## What is a Proxy in Spring AOP?

**Definition:** A Proxy is an object that acts as an intermediary between the caller and the actual target object. It intercepts method calls and allows Spring to execute additional logic before or after the actual method.

## Types of AOP Proxies in Spring

Spring AOP supports two main proxy types:

### 1. JDK Dynamic Proxy

- Uses Java Interface.
- Creates proxy based on the interface.
- Target class must implement an interface.

### 2. CGLIB Proxy

- Uses Class inheritance.
- Creates a subclass of the target class.
- Does not require an interface.
- Cannot proxy `final` classes or override `final` methods.

## Pointcut in Spring AOP

**Definition:** A Pointcut is an expression that selects which methods (Join Points) should execute the Advice.

**In simple terms:**
Our service class has 10 methods. Logging should execute only for the `addfood()` method. The Pointcut decides which method to select.

---

Ref : https://docs.spring.io/spring-framework/reference/core/aop.html
