//package com.crimsonlogic.utility;
//
//import com.crimsonlogic.exception.AuthenticationFailedException;
//import com.crimsonlogic.model.implementationclasses.user.Admin;
//import com.crimsonlogic.model.implementationclasses.user.Customer;
//import com.crimsonlogic.model.implementationclasses.user.CustomsOfficer;
//import com.crimsonlogic.model.implementationclasses.user.PortManager;
//import com.crimsonlogic.model.implementationclasses.user.YardOperator;
//import com.crimsonlogic.service.management.AdminManagement;
//import com.crimsonlogic.service.management.BerthManagement;
//import com.crimsonlogic.service.management.CargoManagement;
//import com.crimsonlogic.service.management.ContainerManagement;
//import com.crimsonlogic.service.management.CustomerManagement;
//import com.crimsonlogic.service.management.CustomsManagement;
//import com.crimsonlogic.service.management.CustomsOfficerManagement;
//import com.crimsonlogic.service.management.InvoiceManagement;
//import com.crimsonlogic.service.management.NotificationManagement;
//import com.crimsonlogic.service.management.PortManagerManagement;
//import com.crimsonlogic.service.management.ScheduleManagement;
//import com.crimsonlogic.service.management.ShipmentManagement;
//import com.crimsonlogic.service.management.VesselManagement;
//import com.crimsonlogic.service.management.YardManagement;
//import com.crimsonlogic.service.management.YardOperatorManagement;
//import com.crimsonlogic.service.operations.AuthenticationOperation;
//import com.crimsonlogic.service.operations.PortManagerOperations;
//
//import java.util.Scanner;
//
//import org.apache.ibatis.session.SqlSession;
//
//public class ApplicationController {
//
//	/*
//	 * ========================================= MANAGEMENT SERVICES
//	 * =========================================
//	 */
//
//	// Service Objects
//	private AdminManagement adminManagement = new AdminManagement();
//
//	private CustomerManagement customerManagement = new CustomerManagement();
//
//	private PortManagerManagement portManagerManagement = new PortManagerManagement();
//
//	private YardOperatorManagement yardOperatorManagement = new YardOperatorManagement();
//
//	private CustomsOfficerManagement customsOfficerManagement = new CustomsOfficerManagement();
//
//	private CargoManagement cargoManagement = new CargoManagement();
//
//	private VesselManagement vesselManagement = new VesselManagement();
//
//	private BerthManagement berthManagement = new BerthManagement();
//
//	private ScheduleManagement scheduleManagement = new ScheduleManagement();
//
//	private ContainerManagement containerManagement = new ContainerManagement();
//
//	private NotificationManagement notificationManagement = new NotificationManagement();
//
//	private PortManagerOperations portManagerOperations = new PortManagerOperations();
//
//	private YardManagement yardManagement = new YardManagement();
//
//	/*
//	 * ========================================= COMMON SERVICES
//	 * =========================================
//	 */
//
//	private final AuthenticationOperation authenticationOperation = new AuthenticationOperation();
//
//	/*
//	 * ========================================= INPUT
//	 * =========================================
//	 */
//
//	private final Scanner scanner = new Scanner(System.in);
//
//	/*
//	 * ========================================= APPLICATION ENTRY
//	 * =========================================
//	 */
//
//	public void startApplication() {
//
//		while (true) {
//
//			System.out.println("\n==============================================");
//
//			System.out.println("   DIGITAL PORT CARGO MANAGEMENT SYSTEM");
//
//			System.out.println("==============================================");
//
//			System.out.println("\n1. ADMIN");
//
//			System.out.println("2. PORT MANAGER");
//
//			System.out.println("3. YARD OPERATOR");
//
//			System.out.println("4. CUSTOMS OFFICER");
//
//			System.out.println("5. CUSTOMER");
//
//			System.out.println("6. EXIT");
//
//			System.out.print("\nEnter Role : ");
//
//			String role = scanner.nextLine().trim().toUpperCase();
//
//			switch (role) {
//
//			case "ADMIN":
//
//				adminLogin();
//
//				break;
//
//			case "PORT MANAGER":
//
//				portManagerLogin();
//
//				break;
//
//			case "YARD OPERATOR":
//
//				yardOperatorLogin();
//
//				break;
//
//			case "CUSTOMS OFFICER":
//
//				customsOfficerLogin();
//
//				break;
//
//			case "CUSTOMER":
//
//				customerAccess();
//
//				break;
//
//			case "EXIT":
//
//				System.out.println("\nThank you for using " + "Digital Port Cargo Management System.");
//
//				return;
//
//			default:
//
//				System.out.println("\nInvalid Role. Please try again.");
//			}
//		}
//	}
//
//	/*
//	 * ========================================= ADMIN LOGIN
//	 * =========================================
//	 */
//
//	private void adminLogin() {
//
//		try {
//
//			Admin admin = authenticationOperation.authenticateAdmin();
//
//			if (admin == null) {
//
//				throw new AuthenticationFailedException("Login failed. Please try again.");
//			}
//
//			adminMenu(admin);
//
//		} catch (AuthenticationFailedException exception) {
//
//			System.out.println("\n" + exception.getMessage());
//		}
//	}
//
//	/*
//	 * ========================================= PORT MANAGER LOGIN
//	 * =========================================
//	 */
//
//	private void portManagerLogin() {
//
//		try {
//
//			PortManager portManager = authenticationOperation.authenticatePortManager();
//
//			if (portManager == null) {
//
//				throw new AuthenticationFailedException("Login failed. Please try again.");
//			}
//
//			portManagerMenu(portManager);
//
//		} catch (AuthenticationFailedException exception) {
//
//			System.out.println("\n" + exception.getMessage());
//		}
//	}
//
//	/*
//	 * ========================================= YARD OPERATOR LOGIN
//	 * =========================================
//	 */
//
//	private void yardOperatorLogin() {
//
//		try {
//
//			YardOperator yardOperator = authenticationOperation.authenticateYardOperator();
//
//			if (yardOperator == null) {
//
//				throw new AuthenticationFailedException("Login failed. Please try again.");
//			}
//
//			yardOperatorMenu(yardOperator);
//
//		} catch (AuthenticationFailedException exception) {
//
//			System.out.println("\n" + exception.getMessage());
//		}
//	}
//
//	/*
//	 * ========================================= CUSTOMS OFFICER LOGIN
//	 * =========================================
//	 */
//
//	private void customsOfficerLogin() {
//
//		try {
//
//			CustomsOfficer customsOfficer = authenticationOperation.authenticateCustomsOfficer();
//
//			if (customsOfficer == null) {
//
//				throw new AuthenticationFailedException("Login failed. Please try again.");
//			}
//
//			customsOfficerMenu(customsOfficer);
//
//		} catch (AuthenticationFailedException exception) {
//
//			System.out.println("\n" + exception.getMessage());
//		}
//	}
//
//	/*
//	 * ========================================= CUSTOMER ACCESS
//	 * =========================================
//	 */
//
//	private void customerAccess() {
//
//		while (true) {
//
//			System.out.println("\n========== CUSTOMER ==========");
//
//			System.out.println("1. REGISTER");
//
//			System.out.println("2. LOGIN");
//
//			System.out.println("3. BACK");
//
//			System.out.print("\nEnter Operation : ");
//
//			String operation = scanner.nextLine().trim().toUpperCase();
//
//			switch (operation) {
//
//			case "REGISTER":
//
//				customerManagement.createEntity();
//
//				break;
//
//			case "LOGIN":
//
//				customerLogin();
//
//				break;
//
//			case "BACK":
//
//				return;
//
//			default:
//
//				System.out.println("\nInvalid Operation.");
//			}
//		}
//	}
//
//	/*
//	 * ========================================= CUSTOMER LOGIN
//	 * =========================================
//	 */
//
//	private void customerLogin() {
//
//		try {
//
//			Customer customer = authenticationOperation.authenticateCustomer();
//
//			if (customer == null) {
//
//				throw new AuthenticationFailedException("Login failed. Please try again.");
//			}
//
//			customerMenu(customer);
//
//		} catch (AuthenticationFailedException exception) {
//
//			System.out.println("\n" + exception.getMessage());
//		}
//	}
//
//	/*
//	 * ========================================= MENUS
//	 * =========================================
//	 */
//
//	private void adminMenu(Admin admin) {
//
//		while (true) {
//
//			System.out.println("\n========== ADMIN MENU ==========");
//
//			System.out.println("1. Manage Customers");
//
//			System.out.println("2. Manage Port Managers");
//
//			System.out.println("3. Manage Yard Operators");
//
//			System.out.println("4. Manage Customs Officers");
//
//			System.out.println("5. View Analytics");
//
//			System.out.println("6. View Dashboard");
//
//			System.out.println("7. Logout");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim().toUpperCase();
//
//			switch (choice) {
//
//			case "1":
//
//				customerManagementMenu();
//
//				break;
//
//			case "2":
//
//				portManagerManagementMenu();
//
//				break;
//
//			case "3":
//
//				yardOperatorManagementMenu();
//
//				break;
//
//			case "4":
//
//				customsOfficerManagementMenu();
//
//				break;
//
//			case "5":
//
//				adminManagement.analytics();
//
//				break;
//
//			case "6":
//
//				adminManagement.dashboard();
//
//				break;
//
//			case "7":
//
//				System.out.println("\nAdmin Logged Out Successfully.");
//
//				return;
//
//			default:
//
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//	private void portManagerMenu(PortManager portManager) {
//
//	    while (true) {
//
//	        System.out.println("\n==============================================");
//
//	        System.out.println("              PORT MANAGER MENU");
//
//	        System.out.println("==============================================");
//
//	        System.out.println("1. Update Profile");
//
//	        System.out.println("2. View Profile");
//
//	        System.out.println("3. Create Container");
//
//	        System.out.println("4. Create Schedule");
//
//	        System.out.println("5. Assign Vessel to Schedule");
//
//	        System.out.println("6. Update Schedule");
//
//	        System.out.println("7. Logout");
//
//	        System.out.print("\nEnter Choice : ");
//
//	        String choice = scanner.nextLine().trim();
//
//	        switch (choice) {
//
//	        case "1":
//
//	            portManagerManagement.updateEntity(
//	                    portManager
//	            );
//
//	            break;
//
//	        case "2":
//
//	            portManagerManagement.viewEntityById(
//	                    portManager
//	            );
//
//	            break;
//
//	        case "3":
//
//	            containerManagement.createEntity();
//
//	            break;
//
//	        case "4":
//
//	            scheduleManagement.createEntity();
//
//	            break;
//
//	        case "5":
//
//	            scheduleManagement.assignVesselToSchedule();
//
//	            break;
//
//	        case "6":
//
//	            scheduleManagement.updateEntity();
//
//	            break;
//
//	        case "7":
//
//	            System.out.println("\nLogged Out Successfully.");
//
//	            return;
//
//	        default:
//
//	            System.out.println("\nInvalid Choice.");
//	        }
//	    }
//	}
//
//	private void yardOperatorMenu(YardOperator yardOperator) {
//
//		while (true) {
//
//			System.out.println("\n==============================================");
//
//			System.out.println("             YARD OPERATOR MENU");
//
//			System.out.println("==============================================");
//
//			System.out.println("1. Update Profile");
//
//			System.out.println("2. View Profile");
//
//			System.out.println("3. Assign Container to Yard");
//
//			System.out.println("4. Remove Container from Yard");
//
//			System.out.println("5. Assign Cargo to Container");
//
//			System.out.println("6. Remove Cargo from Container");
//
//			System.out.println("7. Assign Container to Vessel");
//
//			System.out.println("8. View Container");
//
//			System.out.println("9. View Cargo");
//
//			System.out.println("10. Logout");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim();
//
//			switch (choice) {
//
//			case "1":
//
//			    yardOperatorManagement.updateEntity(
//			            yardOperator
//			    );
//
//			    break;
//
//			case "2":
//
//			    yardOperatorManagement.viewEntityById(
//			            yardOperator
//			    );
//
//			    break;
//
//			case "3":
//
//				System.out.print("\nEnter Container ID : ");
//
//				String yardContainerId = scanner.nextLine().trim().toUpperCase();
//
//				System.out.print("Enter Port ID : ");
//
//				String yardPortId = scanner.nextLine().trim().toUpperCase();
//
//				yardManagement.assignContainerToYard(yardContainerId, yardPortId);
//
//				break;
//
//			case "4":
//
//				System.out.print("\nEnter Container ID : ");
//
//				String removeContainerId = scanner.nextLine().trim().toUpperCase();
//
//				yardManagement.removeContainerFromYard(removeContainerId);
//
//				break;
//
//			case "5":
//
//				containerManagement.assignCargo();
//
//				break;
//
//			case "6":
//
//				containerManagement.removeCargo();
//
//				break;
//
//			case "7":
//
//				containerManagement.assignVessel();
//
//				break;
//
//			case "8":
//			    containerManagement.viewAvailableContainers();
//			    break;
//
//			case "9":
//			    cargoManagement.viewCustomsClearedCargos();
//			    
//			    break;
//
//			case "10":
//
//				System.out.println("\nLogged Out Successfully.");
//
//				return;
//
//			default:
//
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//	private void customsOfficerMenu(CustomsOfficer customsOfficer) {
//
//		CustomsManagement customsManagement = new CustomsManagement(customsOfficer);
//
//		while (true) {
//
//			System.out.println("\n==============================================");
//
//			System.out.println("             CUSTOMS OFFICER MENU");
//
//			System.out.println("==============================================");
//
//			System.out.println("1. Update Profile");
//
//			System.out.println("2. View Profile");
//
//			System.out.println("3. Create Customs Clearance");
//
//			System.out.println("4. Update Customs Clearance");
//
//			System.out.println("5. View Customs Clearance");
//
//			System.out.println("6. View All Customs Clearances");
//
//			System.out.println("7. Logout");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim();
//
//			switch (choice) {
//
//			case "1":
//
//			    customsOfficerManagement.updateEntity(
//			            customsOfficer
//			    );
//
//			    break;
//
//			case "2":
//
//			    customsOfficerManagement.viewEntityById(
//			            customsOfficer
//			    );
//
//			    break;
//
//			case "3":
//
//				customsManagement.createEntity();
//
//				break;
//
//			case "4":
//
//				customsManagement.updateEntity();
//
//				break;
//
//			case "5":
//
//				customsManagement.viewEntityById();
//
//				break;
//
//			case "6":
//
//				customsManagement.viewAllEntities();
//
//				break;
//
//			case "7":
//
//				System.out.println("\nLogged Out Successfully.");
//
//				return;
//
//			default:
//
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//	private void customerMenu(Customer customer) {
//
//	    ShipmentManagement shipmentManagement =
//	            new ShipmentManagement(customer);
//
//	    InvoiceManagement invoiceManagement =
//	            new InvoiceManagement();
//
//	    NotificationManagement notificationManagement =
//	            new NotificationManagement();
//
//	    while (true) {
//
//	        System.out.println(
//	                "\n=============================================="
//	        );
//
//	        System.out.println(
//	                "                CUSTOMER MENU"
//	        );
//
//	        System.out.println(
//	                "=============================================="
//	        );
//
//	        System.out.println("1. Update Profile");
//
//	        System.out.println("2. View Profile");
//
//	        System.out.println("3. Add Cargo");
//
//	        System.out.println("4. Book Shipment");
//
//	        System.out.println("5. View Shipment");
//
//	        System.out.println("6. Update Shipment");
//
//	        System.out.println("7. View My Shipments");
//
//	        System.out.println("8. View Invoices");
//
//	        System.out.println("9. View Notifications");
//
//	        System.out.println("10. Logout");
//
//	        System.out.print("\nEnter Choice : ");
//
//	        String choice =
//	                scanner.nextLine()
//	                        .trim();
//
//	        switch (choice) {
//
//	        case "1":
//
//	        	customerManagement.updateEntity(customer);
//
//	            break;
//
//
//	        case "2":
//
//	            System.out.println(
//	                    "\n========== CUSTOMER DETAILS ==========\n"
//	            );
//
//	            System.out.println(
//	                    "Customer ID      : "
//	                            + customer.getUserId()
//	            );
//
//	            System.out.println(
//	                    "Customer Name    : "
//	                            + customer.getUserName()
//	            );
//
//	            System.out.println(
//	                    "Email            : "
//	                            + customer.getUserEmail()
//	            );
//
//	            System.out.println(
//	                    "Phone Number     : "
//	                            + customer.getUserPhNo()
//	            );
//
//	            System.out.println(
//	                    "GST Number       : "
//	                            + customer.getGstNumber()
//	            );
//
//	            System.out.println(
//	                    "Company Name     : "
//	                            + customer.getCompanyName()
//	            );
//
//	            break;
//
//
//	        case "3":
//
//	            cargoManagement.createEntity(
//	                    customer
//	            );
//
//	            break;
//
//
//	        case "4":
//
//	            shipmentManagement.createEntity();
//
//	            break;
//
//
//	        case "5":
//
//	            shipmentManagement.viewEntityById();
//
//	            break;
//
//
//	        case "6":
//
//	            shipmentManagement.updateEntity();
//
//	            break;
//
//
//	        case "7":
//
//	            shipmentManagement.viewEntityByCustomerId();
//
//	            break;
//
//
//	        case "8":
//
//	            invoiceManagement.viewCustomerInvoices(
//	                    customer
//	            );
//
//	            break;
//
//
//	        case "9":
//
//	            SqlSession notificationSession = null;
//
//	            try {
//
//	                notificationSession =
//	                        MyBatisUtil
//	                                .getSqlSessionFactory()
//	                                .openSession();
//
//	                notificationManagement
//	                        .viewCustomerNotifications(
//	                                customer.getUserId(),
//	                                notificationSession
//	                        );
//
//	            } finally {
//
//	                if (notificationSession != null) {
//
//	                    notificationSession.close();
//
//	                }
//	            }
//
//	            break;
//
//
//	        case "10":
//
//	            System.out.println(
//	                    "\nLogged Out Successfully."
//	            );
//
//	            return;
//
//
//	        default:
//
//	            System.out.println(
//	                    "\nInvalid Choice."
//	            );
//	        }
//	    }
//	}
//
//	private void customerManagementMenu() {
//
//		while (true) {
//
//			System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
//
//			System.out.println("1. Add Customer");
//			System.out.println("2. Update Customer");
//			System.out.println("3. Delete Customer");
//			System.out.println("4. View Customer By ID");
//			System.out.println("5. View All Customers");
//			System.out.println("0. Back");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim();
//
//			switch (choice) {
//
//			case "1":
//				customerManagement.createEntity();
//				break;
//
//			case "2":
//				customerManagement.updateEntity();
//				break;
//
//			case "3":
//				customerManagement.deleteEntity();
//				break;
//
//			case "4":
//				customerManagement.viewEntityById();
//				break;
//
//			case "5":
//				customerManagement.viewAllEntities();
//				break;
//
//			case "0":
//				return;
//
//			default:
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//	private void portManagerManagementMenu() {
//
//		while (true) {
//
//			System.out.println("\n========== PORT MANAGER MANAGEMENT ==========");
//
//			System.out.println("1. Add Port Manager");
//			System.out.println("2. Update Port Manager");
//			System.out.println("3. Delete Port Manager");
//			System.out.println("4. View Port Manager By ID");
//			System.out.println("5. View All Port Managers");
//			System.out.println("6. Reassign Port");
//			System.out.println("0. Back");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim();
//
//			switch (choice) {
//
//			case "1":
//				portManagerManagement.createEntity();
//				break;
//
//			case "2":
//				portManagerManagement.updateEntity();
//				break;
//
//			case "3":
//				portManagerManagement.deleteEntity();
//				break;
//
//			case "4":
//				portManagerManagement.viewEntityById();
//				break;
//
//			case "5":
//				portManagerManagement.viewAllEntities();
//				break;
//
//			case "6":
//				portManagerManagement.reAssignPort();
//				break;
//
//			case "0":
//				return;
//
//			default:
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//	private void yardOperatorManagementMenu() {
//
//		while (true) {
//
//			System.out.println("\n========== YARD OPERATOR MANAGEMENT ==========");
//
//			System.out.println("1. Add Yard Operator");
//			System.out.println("2. Update Yard Operator");
//			System.out.println("3. Delete Yard Operator");
//			System.out.println("4. View Yard Operator By ID");
//			System.out.println("5. View All Yard Operators");
//			System.out.println("6. Reassign Yard");
//			System.out.println("0. Back");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim();
//
//			switch (choice) {
//
//			case "1":
//				yardOperatorManagement.createEntity();
//				break;
//
//			case "2":
//				yardOperatorManagement.updateEntity();
//				break;
//
//			case "3":
//				yardOperatorManagement.deleteEntity();
//				break;
//
//			case "4":
//				yardOperatorManagement.viewEntityById();
//				break;
//
//			case "5":
//				yardOperatorManagement.viewAllEntities();
//				break;
//
//			case "6":
//				yardOperatorManagement.reAssignYard();
//				break;
//
//			case "0":
//				return;
//
//			default:
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//	private void customsOfficerManagementMenu() {
//
//		while (true) {
//
//			System.out.println("\n========== CUSTOMS OFFICER MANAGEMENT ==========");
//
//			System.out.println("1. Add Customs Officer");
//			System.out.println("2. Update Customs Officer");
//			System.out.println("3. Delete Customs Officer");
//			System.out.println("4. View Customs Officer By ID");
//			System.out.println("5. View All Customs Officers");
//			System.out.println("6. Reassign Inspection Zone");
//			System.out.println("0. Back");
//
//			System.out.print("\nEnter Choice : ");
//
//			String choice = scanner.nextLine().trim();
//
//			switch (choice) {
//
//			case "1":
//				customsOfficerManagement.createEntity();
//				break;
//
//			case "2":
//				customsOfficerManagement.updateEntity();
//				break;
//
//			case "3":
//				customsOfficerManagement.deleteEntity();
//				break;
//
//			case "4":
//				customsOfficerManagement.viewEntityById();
//				break;
//
//			case "5":
//				customsOfficerManagement.viewAllEntities();
//				break;
//
//			case "6":
//				customsOfficerManagement.reAssignInspectionZone();
//				break;
//
//			case "0":
//				return;
//
//			default:
//				System.out.println("\nInvalid Choice.");
//			}
//		}
//	}
//
//}