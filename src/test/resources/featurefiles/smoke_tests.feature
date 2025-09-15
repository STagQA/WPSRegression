Feature:This file contains basic check and health of the application
  @Smoket0 @Smoke @Temp
  Scenario:The current URl schemes should be HTTPS
    When User Open Concept and check URL
    And User assert it with HTTPS
    And User fetch cookies

  @smoket1 @Smoke #Logout test
  Scenario:Checking login and and Logout functionality
    Given User lands On Concept login Page
    And User Logout successfully from profile with initials 'SP'

  @smoke2 @Smoke #Role Based access #Super User
  Scenario:Role based access super User
    Given User login to Concept
    When User verify User Initials as 'SP'
    When User click on Work Order Management Tab
    And User Verify left panel options

  @smoke3 @Smoke
  Scenario:Role based access Supplier  access
    Given User login to Concept
    And User Logout successfully from profile with initials 'SP'
    And User click on Log In button
    #add supplier id and password
    And User fill id and password and click on login
    When User click on Work Order Management Tab
    And User fetch left Panel options

   @smoke4 @Smoke  #Sorting WO by Id functionality
  Scenario: WO sorting functionality
    Given User login to Concept
    When User click on Work Order Management Tab
    And User click on filter WO by id tab and verify WO appear "CWR:1303"

  @smoke5 @Smoke
  Scenario: Left bottom panel is visible
    Given User login to Concept
    And User verify left bottom panel options are visible

  @smoke6 @Smoke
  Scenario:WO sorting options are available
    Given User login to Concept
    When User click on Work Order Management Tab
    And User verify WO sorting options are available

  @smoke7 @Smoke
  Scenario:To create WO +NEW option is working
    Given User login to Concept
    When User click on Work Order Management Tab
    And User click on plus sign button
    And User Verify new Window for creating WO opens

  @smoke8 @Smoke
  Scenario: To create WO Advanced HelpdeskTab is working
    Given User login to Concept
    When User click on Work Order Management Tab
    And User click on Advanced Helpdesk
    And User Verify new Window for creating WO opens

  @smoke9 @Smoke #Sorting WO by Id functionality
  Scenario: WO sorting functionality
    Given User login to Concept
    When User click on Work Order Management Tab
    And User click on filter WO by id tab and verify WO appear "CWR:1303"
    And User open filtered WO as titled "CWR:1303"
    And User Verify intended WO has been opened
    And User click on LogNote Tab
    And User click on GeneralTab

   @smoke10 @Smoke # WO ticket left panel access super user
   Scenario: WO change access superuser
     Given User login to Concept
     When User click on Work Order Management Tab
     And User click on filter WO by id tab and verify WO appear "CWR:1303"
     And User open filtered WO as titled "CWR:1303"
     And User Verify intended WO has been opened
     And User fetch WO left panel option

   @smoke11 @Smoke #Supplier WO ticket left panel options
     Scenario: WO change access supplier
     Given User login to Concept
     And User Logout successfully from profile with initials 'SP'
     And User click on Log In button
    #add supplier id and password
     And User fill id and password and click on login
     When User click on Work Order Management Tab
     And User click on  supplier "Work Orders" tab
     And User click on filter WO by id tab and verify WO appear "CWR:1303"
     And User open filtered WO as titled "CWR:1303"
     And User Verify intended WO has been opened
     And User fetch WO left panel option and verify less permissions displayed

     @smoke12 @Smoke #Checking history button functionality
    Scenario: Checking History button functionality
     Given User login to Concept
     When User click on Work Order Management Tab
     And User click on filter WO by id tab and verify WO appear "CWR:1323"
     And User click on History button
     And User click on filter WO by id tab and verify WO appear "CWR:1323"

    @Smoke13 @Smoke #Purpose is to check whole scenario end to end an dchecking all functionalities of WO
    Scenario Outline:Validate Mandatory Pre-Invoice Audit for High-Cost WOs Without Approved Quotes
      Given User lands on MainPage
      When User click on Work Order Management Tab
      And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
      And User click on LognotesTab and check WO status and verify it is "Quote Required"
      And User create billable quote requested by "Ravi Somayajula"
      And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
      And User issue the Quote
      And User close the Quote window
    #And User approve the Quote
    #Quoting process
      And User click on LognotesTab and check WO status and verify it is "L1 Quote Review"
      And User click on LogNote Tab
      And On Lognote Page user check WO status as "L1 Quote Review "
      Then User Generate Lognote for "L1 Quote Review Complete"
      And User click on Save and close Button of LognoteTab
      And User click on GeneralTab
      And User click on LognotesTab and check WO status and verify it is "L2 Asset Team Quote Review"
      And User click on LogNote Tab
      And On Lognote Page user check WO status as "L2 Asset Team Quote Review"
      Then User Generate Lognote for "L2 Asset Team Review Complete"
      And User click on Save and close Button of LognoteTab
      And User click on GeneralTab
      And User click on LognotesTab and check WO status and verify it is "L4 Quote Approval Required"
      And On Lognote Page user check WO status as "L4 Quote Approval Required"
      Then User Generate Lognote for "L4 Quote Review Complete"
      And User click on Save and close Button of LognoteTab
      And User click on GeneralTab
      And User set WO status as "Quote Approved"
  # Quoting process ends
      And User click on LogNote Tab
      And User click on GeneralTab
      And User set WO status as "Work In Progress"
      And User click on Financials Tab
      And User fills Actual Stock as "400" and Actual labour as "400"
      And User fills Actual time as "05" hours and "00" minutes
      And User Click on Financial Save Button
      And User click on GeneralTab
      And User click on LogNote Tab
      And User click on Documents Tab
      And User fill WO details as "<Problem>" class as "<ComDocClass>" and Sub class as "<ComDocSubClass>"
      And Select repository as "<Repository>"
      And User Upload document
      And User click on Save and close Button of DocumentTab
      And User click on GeneralTab
      And User set WO status as "Work Complete on Site"
      And User Refresh Work order
      And User set WO status as "Work Order Complete"
      And User Refresh Work order
      And User click on LognotesTab and check WO status and verify it is "Pre Invoice Audit"
      And User click on GeneralTab
      And User set WO status as "AFP Ready"
      And User click on LognotesTab and check WO status and verify it is "AFP Ready"
      Then User Switch to AFP invoice module software
      And User verify it is on AFPPreapproveTab
      And User click on AFP main panel option "SubmitAFP"
      And User verify it is on "Submit AFP" page
      And User click on contactGroupId and select option as "<contactGroupID>"
      And User select AFP catagory as "<AFPCatagory>"
      And User click on subcatagory and choose as "<AFpSubCatagory>"
      And User filter the work order
      And User verify intended WO is filtered and displayed
      And User close the AFP Module
      Examples:
        |Problem|Contractor  |Repository|ComDocClass|ComDocSubClass|contactGroupID|AFPCatagory|AFpSubCatagory|
        |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|Completion Certificates|Completion Certificates|Cushman & Wakefield|Variable|BAU|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


  @smoke13 @Temp @Smoke
  Scenario: Checking mainWindow left Panel options are working
    Given User login to Concept
    When User click on Work Order Management Tab
    And User click on tab and verify new window does get open and verify its title as NewWindowName and Same page elements
    |TabName                        |NewWindow|NewWindowName                |locator                           |
    |Work Orders                    |false    |                             |css:#ctl00_FillLayoutPanelContent |
    |Advanced Helpdesk              |true     |New Entity                   |                                  |
    |Contact Work Orders            |true     |Contact Work Orders          |                                  |
    |Helpdesk                       |true     |New Entity                   |                                  |
    |Work Order Appointments        |false    |                             |text:Appointment Type             |
    |Historic PPM Issues            |false    |                             |text:Historic PPMs                |
    |Issue PPMs                     |false    |                             |text:PPM Details                  |
    |PPM Planner                    |true     |PPM Planner                  |                                  |
    |PPM Planner Report             |true     |PPM Planner Report Parameter |                                  |
    |Planned Maintenance Summary    |true     |Planned Maintenance Summary  |                                  |
    |Resource Planner               |true     |Resource Planner             |                                  |
    |Scheduled Work Order Templates |false    |                             |text:Scheduled Work Order Template|
    |Timesheets                     |false    |                             |text:Time Records                 |
    |Work Permits                   |false    |                             |text:Permit Title                 |




