# 💡 Strategy Design Pattern

## 🧠 Introduction
The **Strategy Design Pattern** is a **behavioral design pattern** that enables selecting an algorithm’s behavior at runtime.  
Instead of embedding multiple conditional statements to handle different behaviors, this pattern allows you to define **a family of algorithms (strategies)**, encapsulate each one in a separate class, and make them **interchangeable**.

It provides a clean way to **separate behavior (strategy)** from the **context (main system)** that uses it.

---

## ⚙️ Core Concept
At its core, the Strategy Pattern involves three main components:

1. **Strategy Interface** – Defines a common set of methods that all concrete strategies must implement.
2. **Concrete Strategies** – Different implementations of the strategy interface, each providing a distinct behavior.
3. **Context Class** – Maintains a reference to a strategy and delegates execution to it, allowing behavior to change dynamically at runtime.

---

## 🏦 Real-World Example: Online Payment System

### 📘 Scenario
Consider an **e-commerce checkout system** that supports multiple payment methods:
- **Credit Card**
- **UPI**
- **Net Banking**
- **Cash on Delivery**

Each payment method processes transactions differently, but they all share a **common goal** — to complete the payment successfully.

Instead of cluttering the checkout logic with multiple `if-else` conditions for each payment method, the **Strategy Pattern** allows us to:
- Define a **common interface** (`PaymentStrategy`)
- Implement separate strategies for each payment type
- Dynamically switch between them during runtime

---

## 🧩 Implementation Breakdown

### 🧱 1. Strategy Interface
Defines the standard method for payment processing:
```java
public interface PaymentStrategy {
    void pay(double amount);
}
```

---

### 💳 2. Concrete Strategy Implementations

#### 🔹 CreditCardPayment
Handles payment through credit cards.  
Includes fields like **card number** and **cardholder name**, and simulates authorization and transaction confirmation.

#### 🔹 UPIPayment
Implements payment using a **UPI ID** (e.g., `user@upi`).  
Simulates instant payment confirmation through UPI networks like Google Pay or PhonePe.

#### 🔹 NetBankingPayment
Handles payments via **Internet Banking** using **bank name** and **account number**.  
Represents a secured transaction through bank gateways.

#### 🔹 CashOnDeliveryPayment
A simple strategy for **offline payment** at the time of delivery.  
No online transaction occurs; the system just confirms the order.

---

### 🧠 3. Context Class – `PaymentContext`
The **context** acts as a mediator between the client (checkout system) and the strategies.  
It holds a reference to a `PaymentStrategy` and uses it to process payments without knowing *which* payment method is being used.

```java
public class PaymentContext {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void makePayment(double amount) {
        paymentStrategy.pay(amount);
    }
}
```

---

## ⚙️ Technical Aspects

### ✅ Design Benefits
- **Open/Closed Principle (OCP):**  
  New payment methods can be added without modifying existing code.
- **Encapsulation of Behavior:**  
  Each strategy encapsulates a distinct payment behavior.
- **Runtime Flexibility:**  
  The system can change the payment method dynamically based on user choice.
- **Low Coupling:**  
  The context and strategies are loosely coupled through an interface.

---

### 🧰 Key Concepts Used
| Concept | Description |
|----------|-------------|
| **Interface-based Design** | All payment methods implement a common interface. |
| **Polymorphism** | Allows switching between strategies without changing client code. |
| **Encapsulation** | Payment logic is contained within individual strategy classes. |
| **Dependency Injection** | The strategy is injected into the context dynamically. |

---

## 🧠 How It Works – Flow Summary
1. The **user** selects a payment method at checkout.  
2. The **context** (PaymentContext) sets the corresponding payment strategy.  
3. The context calls the `pay()` method on the selected strategy.  
4. The chosen strategy executes its unique payment process.  
5. The system completes the transaction seamlessly without modifying any shared code.

---

## 🔍 Example Use Case Flow
| Step | Action | Strategy in Use |
|------|--------|----------------|
| 1 | User chooses Credit Card | `CreditCardPayment` |
| 2 | System calls `pay(2500)` | Executes Credit Card logic |
| 3 | User switches to UPI | `UPIPayment` replaces the strategy |
| 4 | System calls `pay(1500)` | Executes UPI logic |
| 5 | Future addition of PayPal | Just add `PayPalPayment` class, no core change |

---

## 🧾 Summary
The **Strategy Design Pattern** in this payment system:
- Simplifies adding new payment methods  
- Keeps the code organized and maintainable  
- Reduces conditional complexity  
- Promotes scalability and flexibility  

It’s a prime example of using **behavioral design patterns** to build adaptable, modular systems.

---

## 📘 Keywords
**Design Patterns**, **Strategy Pattern**, **Behavioral Patterns**, **Encapsulation**, **Loose Coupling**, **Polymorphism**, **Open/Closed Principle**, **Dynamic Behavior Selection**, **E-Commerce Payment System**.
