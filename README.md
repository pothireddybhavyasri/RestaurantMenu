<p align="center">
  <img src="./public/readme/animated-hero.svg" alt="Restaurant Menu Billing — Java Swing Ordering and Instant Bill Calculation GUI." width="100%">
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-Swing%20GUI-007BA7?style=flat-square&labelColor=050505&logo=openjdk&logoColor=F8FAFC">
  <img alt="Layout" src="https://img.shields.io/badge/Grid-GridLayout%206x2-00A6D6?style=flat-square&labelColor=050505">
  <img alt="Branch" src="https://img.shields.io/badge/Source-javacode%20branch-8B5CF6?style=flat-square&labelColor=050505">
</p>

<h3 align="center">A Java Swing restaurant ordering and billing desktop interface computing itemized totals instantly across menu quantities.</h3>

<p align="center">
  <a href="#-the-problem">The problem</a> ·
  <a href="#-the-solution">The solution</a> ·
  <a href="#-how-it-works">How it works</a> ·
  <a href="#-menu-pricing-bill-calculator">Menu Pricing & Bill Calculator</a> ·
  <a href="#-workflow">Workflow</a> ·
  <a href="#-architecture">Architecture</a> ·
  <a href="#-local-setup--usage">Setup</a>
</p>

---

## ◆ The problem

Manual order tallying slows down counter service and introduces simple arithmetic mistakes on multi-item orders.

A lightweight billing form turns item quantities into an immediate total:

**How do structured Swing grids and action events deliver instant itemized billing?**

---

## ◆ The solution

Restaurant Menu (`RestaurantMenu.java`) organizes fixed menu items, quantity fields, and bill generation inside a clean `GridLayout(6, 2, 10, 10)` window:

- 4 itemized menu rows with pre-populated `0` quantity defaults: `Pizza (₹120)`, `Burger (₹80)`, `Fries (₹50)`, and `Coke (₹40)`
- Instant calculation triggered via `Generate Bill` (`ActionListener`)
- Live total readout rendered in the bottom label (`Total Bill: ₹...`)
- Clean `400x300` Swing window with zero external dependencies

```text
Enter Item Quantities (Pizza, Burger, Fries, Coke)
       ↓
Click Generate Bill
       ↓
Parse Integer Quantities
       ↓
Compute Weighted Sum (120, 80, 50, 40)
       ↓
Update Total Bill Label
       ↺
```

Implemented in `RestaurantMenu.java` on the `javacode` branch.

---

## ◆ How it works

<p align="center">
  <b>Set Quantities → Generate Bill → Multiply Prices → Sum Total → Display ₹</b>
</p>

<table>
<tr>
<td width="33%" valign="top">

**Grid Menu Layout**

Uses `GridLayout(6, 2, 10, 10)` to align item labels and quantity fields neatly.

</td>
<td width="33%" valign="top">

**Pre-Initialized Inputs**

Defaults all four `JTextField` quantities to `0` so partial orders compute smoothly.

</td>
<td width="33%" valign="top">

**Instant Calculation**

Computes `(pizza * 120) + (burger * 80) + (fries * 50) + (coke * 40)` on click.

</td>
</tr>
<tr>
<td valign="top">

**Immediate Total**

Updates `Total Bill: ₹<total>` right inside the main frame.

</td>
</tr>
</table>

---

## ◆ Menu Pricing & Bill Calculator

`RestaurantMenu` pairs clean tabular alignment with direct integer arithmetic:

- Menu items: Pizza (`₹120`), Burger (`₹80`), Fries (`₹50`), Coke (`₹40`).
- Single `ActionListener` computes and updates the total bill in place.

<table>
<tr>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/menu-grid.svg" alt="6x2 Itemized Menu Table" width="100%"></td>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/billing-calc.svg" alt="Instant Total Computation" width="100%"></td>
</tr>
</table>

---

## ◆ Workflow

<p align="center">
  <img src="./public/readme/workflow.svg" alt="Restaurant Menu Billing Workflow" width="100%">
</p>

Pre-initialized quantity fields keep multi-item ordering fast and accurate.

---

## ◆ Why Restaurant Menu Billing

A focused point-of-sale exercise shows how Swing grid layouts map naturally to real-world tabular billing workflows.

**Four menu items. One click. Instant bill total.**

---

## ◆ Product

### Menu Grid (`RestaurantMenu`)

Configures `400x300` `JFrame` with `GridLayout(6, 2)` item rows.

### Bill Calculator (`actionPerformed`)

Parses quantities and updates the total bill label.

---

## ◆ Technology

| Layer | Technology |
| --- | --- |
| Language | Java (JDK) |
| UI Framework | Java Swing (`JFrame`, `GridLayout`, `JTextField`, `JButton`) |
| Source Branch | `javacode` (`RestaurantMenu.java`) |

---

## ◆ Architecture

<p align="center">
  <img src="./public/readme/architecture.svg" alt="Restaurant Menu Billing System Architecture" width="100%">
</p>

- Source code (`RestaurantMenu.java`) is stored on the `javacode` branch.

---

## ◆ Local Setup & Usage

Checkout the `javacode` branch where `RestaurantMenu.java` resides:

```bash
git clone https://github.com/pothireddybhavyasri/RestaurantMenu.git
cd RestaurantMenu
git checkout javacode
javac RestaurantMenu.java
java RestaurantMenu
```

---

## ◆ Source

[**https://github.com/pothireddybhavyasri/RestaurantMenu**](https://github.com/pothireddybhavyasri/RestaurantMenu)

---

## ◆ Built with purpose

> **Simple counter-billing interfaces work best when pricing, inputs, and totals stay visible at a glance.**

**Clean grid. Fixed rates. Instant total.**
