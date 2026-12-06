# Cash & Carry FX

A JavaFX desktop application that demonstrates a small cash-and-carry store workflow. Users choose an **Admin** or **Cashier** role, manage a sample product inventory, build a shopping cart, and view a checkout receipt.

> **Project context:** This is an Object-Oriented Programming lab assignment implemented in Java. The application is a learning/demo project, not a production point-of-sale system.

## Contents

- [Features](#features)
- [Demo inventory](#demo-inventory)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Using the application](#using-the-application)
- [Project structure](#project-structure)
- [Object-oriented design](#object-oriented-design)
- [Data, receipts, and current limitations](#data-receipts-and-current-limitations)
- [Build and tests](#build-and-tests)
- [Live Documetation](#live-documetation)
- [Generated API documentation](#generated-api-documentation)
- [Contributors](#contributors)

## Features

### Admin

- View the store inventory, including product IDs, prices, and stock status.
- Add products with an ID, name, price, and initial quantity.
- Restock an existing product by ID.
- Delete a product from the inventory.
- Return to the login screen using **Logout**.

### Cashier

- View the current inventory.
- Add products to a cart by product ID and quantity.
- Add more units of an item already in the cart.
- Prevent checkout quantities from exceeding available stock.
- View cart item subtotals and a grand total at checkout.
- Deduct purchased quantities from inventory when the receipt is displayed.

### Input checks

The app requires a non-empty username before entering either role. Product creation and checkout validate numeric values and reject negative prices, negative stock, and non-positive purchase quantities. Product IDs are matched without regard to letter case.

## Demo inventory

The application starts with these products each time it launches:

| Product ID | Product | Price | Initial stock |
| --- | --- | ---: | ---: |
| `P101` | Sugar (1kg) | Rs. 150.0 | 10 |
| `P102` | Flour (10kg) | Rs. 1100.0 | 5 |
| `P103` | Cooking Oil (1L) | Rs. 550.0 | 0 |

The cooking oil is included as an example of an out-of-stock product.

## Requirements

- **Java Development Kit (JDK):** The NetBeans project is configured for Java source/target level 27 (`JDK_27__FX_`). Use a compatible JDK and configure it as the project's Java platform.
- **JavaFX:** The project uses JavaFX. Ensure a JavaFX-enabled platform/SDK is available to the project; JavaFX is not included in most standard JDK distributions.
- **Apache Ant / Apache NetBeans:** The project includes a NetBeans Ant build (`build.xml` and `nbproject/`). Opening and running it in NetBeans is the simplest way to use the configured JavaFX platform.

If your installed JDK or JavaFX version differs from the configured platform, update the NetBeans platform/project settings to match your local setup.

## Getting started

### Run from Apache NetBeans

1. Open the project folder in Apache NetBeans.
2. Confirm that the project has a Java platform configured with a compatible JDK and JavaFX SDK. The checked-in project settings refer to `JDK_27__FX_`.
3. Select **Clean and Build** to compile the project.
4. Select **Run Project** to launch the GUI.
5. Enter any non-empty username and choose **Admin** or **Cashier**.

### Run with Ant

From the project root, use the Ant targets supplied by the NetBeans project:

```bash
ant clean
ant run
```

The JavaFX platform must be configured and available to Ant/NetBeans for the run target to launch the GUI. In NetBeans, use **Clean and Build** if you want to create the build artifacts without launching the application.

## Using the application

1. **Choose a role:** Enter a username on the welcome screen, then click **Admin** or **Cashier**. The username is a label only; there is no password or account verification.
2. **Manage inventory as Admin:** Use the menu to view inventory, restock by product ID, add a product, or delete a product. Use **Back** to return to the admin menu.
3. **Create a sale as Cashier:** Open **Process Billing**, enter a product ID and quantity, then click **Add to Cart**. Repeat for other items as needed.
4. **Check out:** Click **Checkout** to display the receipt and update stock, or type `done` in the product ID field and click **Add to Cart**.
5. Click **Done** on the receipt to return to the cashier menu.

## Project structure

```text
CashAndCarryGUI/
├── src/
│   └── cashandcarrygui/
│       ├── CashAndCarryGUI.java  # JavaFX screens and application workflows
│       ├── Product.java          # Product data and display behavior
│       ├── CartItem.java         # A product and its quantity in a cart
│       └── Displayable.java      # Product display contract
├── test/                         # Test source root (currently empty)
├── docs/                         # Generated Javadoc site
├── nbproject/                    # NetBeans and JavaFX project configuration
├── build.xml                     # Ant build entry point
└── README.md
```

## Object-oriented design

All application classes are in the `cashandcarrygui` package.

- **`CashAndCarryGUI`** extends JavaFX `Application` and owns the screens, current role/session labels, in-memory inventory, and cart workflow.
- **`Product`** stores a product ID, name, price, and stock quantity. It implements `Displayable` and provides overloaded constructors, including constructor chaining.
- **`CartItem`** associates a `Product` with a purchase quantity and calculates its subtotal.
- **`Displayable`** defines the `displayInfo()` contract implemented by `Product`.

## Data, receipts, and current limitations

- Inventory and cart data are held in memory. Changes are lost when the application closes; the initial demo inventory is recreated on the next launch.
- Role selection is not authentication or authorization. Any entered username can choose either role.
- The receipt screen displays line items, date/time, and a grand total. **Receipt data is not persisted to a file**, despite the current screen text saying it was saved to `da-receipt.txt`.
- There is no database, tax/discount calculation, payment processing, or automated test suite in the current project.
- This application is intended for coursework and demonstration. Do not use it to process real transactions or store real customer data.

## Build and tests

Download and Install/Setup these Pre Reqs:
- [Git](https://git-scm.com/install/), 
- Apache Netbeans IDE - [Windows](https://sourceforge.net/projects/apache-netbeans.mirror/)/[Lunix](https://snapcraft.io/netbeans)
- [Zulu JavaFX 27](https://www.azul.com/downloads/?package=jdk-fx#zulu) - Download this According to the JDK you've already Installed.

The application is built using the NetBeans-generated Ant configuration and JavaFX Ant integration.

1 . Clone this Repository in your Folder using Git with the command: ``git clone https://github.com/zakiuhh/cac-fx.git``
2 . Open The Project in Netbeans, and Press ``Shift + F6`` (or if have the Fn key, press ``Shift + Fn + F6``).

The `test/` source directory is currently empty, so there are no project tests to run yet. The application can be checked manually by launching it and trying both roles, inventory changes, stock-limit validation, and checkout.

## Live Documetation

The Live Preview of the Documentation for this Project is [here](https://zakiuhh.github.io/cac-fx/)

## Generated API documentation

Generated Javadoc is included in [`docs/index.html`](docs/index.html). Open that file in a browser to browse the documented package and classes.

## Contributors

- Ufaq SP26-BCS-009 ([Github](https://github.com/ufaq-spec))
- Mojiz SP26-BCS-044 ([Github](https://github.com/beepmojiz), [LinkedIn](https://linkedin.com/in/mk12584))
- Zaki SP26-BCS-048 ([Portfolio](https://zakiuhh.vercel.app), [Github](https://github.com/zakiuhh))
