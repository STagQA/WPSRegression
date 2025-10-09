Feature: Happy path scenarios

 #488
 #MFR:201458 - Air Con | HS- Air Con Fault - Repair
  #problem type has been changed update in every test except this one
  @SC001 @T1 @T14 @Old @Regression
  Scenario Outline:Auto-History Routing for Non-Billable WOs Without Quote or Cost
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User set service type as "Non Billable"
#    And User click on save button of General tab
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User Refresh Work order
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And Verify status as "Status: HISTORY-COMPLETE"
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|

   #Done
  @SC002 @T2 @Regression
  Scenario Outline: Process Abortive Charges for Cancelled Work Orders
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on LogNote Tab
    And User Generate Lognote for "Cancel - Work no longer required"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User Refresh Work order
    And User click on LogNote Tab
    And User Generate Lognote for "Abortive Charges Required - Aborted Visit"
    And User make comment as "Engineer visited already Testing SP"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    #New step of saving WO id
    And User save child WO id
    And User click on LognotesTab and check WO status and verify it is "Abortive Costs Required"
    And User click on GeneralTab
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LognotesTab and check WO status and verify it is "Completion Correction Required"
    And User click on "Completion Correction Required" lognote of linked WO
    Then User fetch the message from lognote comment box and verify reason as "<Message>"
    And User switch to main window
    And User click on Financials Tab
    And User fills Actual Stock as "200" and Actual labour as "200"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on LogNote Tab
    And User click on Documents Tab
    And User fill WO details as "<Problem>" class as "<ComDocClass>" and Sub class as "<ComDocSubClass>"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User Refresh Work order
    And User click on LognotesTab and check WO status and verify it is "Pre Invoice Audit"
    And User click on GeneralTab
    And User set WO status as "AFP Ready"
    And User click on LognotesTab and check WO status and verify it is "AFP Ready"
    Then User Switch to AFP invoice module software
    And User verify it is on AFPPreapproveTab
    And User click on AFP main panel option "SubmitAFP"
    And User verify it is on "Submit AFP" page
    And User click on contactGroupId and select option as "Cushman & Wakefield"
    And User select AFP catagory as "Exception"
    And User click on subcatagory and choose as "Exceptions"
    And User filter the child work order
    And User close the AFP Module
    Examples:
      |Problem|Contractor  |Repository|Message|ComDocClass|ComDocSubClass|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|>Actual Costs - Fail - Actual Costs are required and missing\\n>Compliance Certificate - Fail - Required Document not found|Abortive Costs|Supporting Evidence|

    ##Need to depricate kept for individual AFP Testing
    @Tempafp
    Scenario:AFP module testing
      Then User Switch to AFP invoice module software
      And User click on AFP main panel option "SubmitAFP"
      And User click on AFP main panel option "PreapproveAFP"
      And User verify it is on AFPPreapproveTab
 #     And User select AFP catagory as "Variable"
  #    And User click on subcatagory and choose as "BAU"
      And User click on AFP main panel option "SubmitAFP"
      And User verify it is on "Submit AFP" page
      And User click on contactGroupId and select option as "Cushman & Wakefield (PRJ)"
      And User select AFP catagory as "Variable"
      And User click on subcatagory and choose as "BAU"
      And User filter the child work order


      #And User select AFP catagory as "Variable"
      #And User click on subcatagory and choose as "BAU"

  @SC004 @Regression @linkedWO @Old @T3
  Scenario Outline:Full Lifecycle Validation of Billable Remedial Work Order with Parent-Child Linking.
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on Associate Work Orders Tab
    And User click on Link New Work Order Tab
    And  User create New WorkOrder
    And User put problem type as "<Problem>"
    And User put source as "Email - Other"
    And User put discipline as "Remedial"
    And USer select fault code as "<faultCode>"
    And User click on save button of Work Order Creation page
    ##This step need to remove as it is in WO status is blank
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User set WO status as "Pending Approval"
    And User click on LognotesTab and check WO status and verify it is "Pending Approval"
    And User click on GeneralTab
    And User click on LogNote Tab
    Then User Generate Lognote for "Remedial Recommendation Authorised"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LognotesTab and check WO status and verify it is "Assigned"
    And User click on GeneralTab
    And User comeback on main Work Order page
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    Examples:
      |Problem|Contractor |faultCode|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|FC055 - Remedial Recommendation|

        #refine pending
  @SC005 @Regression @linkedWO @remidial @Old @T4
  Scenario Outline: To create CallOff Work Order and send that Order to Pre invoice Audit
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on Associate Work Orders Tab
    And User click on Link New Work Order Tab
    And User create new Log off Work Order
    And User put problem type as "<Problem>"
    And User put source as "Email - Other"
    And User put discipline as "Call Off Interim Inv"
    And User set fault code as "PROJECT - Service Tower Supplier Project Work"
    And User click on save button of Work Order Creation page
    And User click on LogNote Tab
    ##new implementation
    And User click on GeneralTab
    And User save child WO id
    And User click on LogNote Tab
    ##ends here
    And User Generate Lognote for "Interim Invoice Required"
    And User put "400" as in Financial Value
    And User comment as "Needed For Testing SP"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User set WO status as "Quote Approved"
    And User click on LognotesTab and check WO status and verify it is "Quote Approved"
    And User click on GeneralTab
    And User click on Financials Tab
    And User fills Actual Stock as "400" and Actual labour as "400"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on Documents Tab
    And User fill WO details as "<Problem>" class as "<ComDocClass>" and Sub class as "<ComDocSubClass>"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User click on LognotesTab and check WO status and verify it is "Work Complete on Site"
    And User click on GeneralTab
    And User set WO status as "Work Order Complete"
    And User click on LognotesTab and check WO status and verify it is "Work Order Complete"
    And User click on GeneralTab
    And User click on LognotesTab and check WO status and verify it is "Pre Invoice Audit"
    #Afp module
    And User click on GeneralTab
    And User set WO status as "AFP Ready"
    And User click on LognotesTab and check WO status and verify it is "AFP Ready"
    Then User Switch to AFP invoice module software
    And User verify it is on AFPPreapproveTab
    And User click on AFP main panel option "SubmitAFP"
    And User verify it is on "Submit AFP" page
    And User click on contactGroupId and select option as "Cushman & Wakefield"
    And User select AFP catagory as "Call Off"
    And User click on subcatagory and choose as "Service Tower Projects"
    And User filter the child work order
    #Verification in AFp module is pending
    And User close the AFP Module
    And User comeback on main Work Order page
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    Examples:
      |Problem|Contractor  |Repository|Message|ComDocClass|ComDocSubClass|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|>Actual Costs - Fail - Actual Costs are required and missing\\n>Compliance Certificate - Fail - Required Document not found|Completion Certificates|Completion Certificates|

    #Do not execute
     #MFC:2532 - Complaint | OS- Catering (Mitie)
  @SC005 @T5
  Scenario Outline: Complaint Work Order Lifecycle Validation from Logging to History Status
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Comp Raised"
    And User click on GeneralTab
    And User set WO status as "Acknowledged"
    And User Refresh Work order
    And User set WO status as "In Progress"
    And User Refresh Work order
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User click on LogNote Tab
    And User click on GeneralTab
    And User Refresh Work order
    And Verify status as "Status: HISTORY-COMPLETE"
    Examples:
      | Problem                  | Contractor                                           |
      | Complaint \| OS- Cleaning | CWC - Cushman & Wakefield Compliments and Complaints |

  @SC006 @T6 @Regression
  Scenario Outline: Handling Compliment Work Orders for Recognition and Reporting
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Assigned"
    And User click on GeneralTab
    And User set WO status as "Acknowledged"
    And User Refresh Work order
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User click on LogNote Tab
    And User click on GeneralTab
    And User Refresh Work order
    And Verify status as "Status: HISTORY-COMPLETE"
    Examples:
      |Problem|Contractor  |
      |Compliment regarding KBR|CWC - Cushman & Wakefield Compliments and Complaints|


   #CWC:102 - Complaint | OS- Cleaning
  #MFC:2533 - Complaint | OS- Catering
  #MFC:2532 - Complaint | OS- Catering (Mitie)
  #developer working on oh misc cost issue DWP-12619
    #new scenario has been added by me ##DO  not know weather to depricate or not
  @SC012 @Regression @Old
  Scenario Outline: Create complaint of catering Mitie
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Comp Raised"
    And User click on GeneralTab
    And User set WO status as "Acknowledged"
    And User click on LognotesTab and check WO status and verify it is "Acknowledged"
    And User click on GeneralTab
    And User set WO status as "In Progress"
    And User click on LognotesTab and check WO status and verify it is "In Progress"
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User click on LognotesTab and check WO status and verify it is "Work Complete on Site"
    And User click on GeneralTab
    And User set WO status as "Work Order Complete"
    And User click on LogNote Tab
    And User click on GeneralTab
    Then Verify status as "Status: HISTORY-COMPLETE"
    Examples:
      |Problem|Contractor  |
      |Complaint \| OS- Cleaning|CWC - Cushman & Wakefield Compliments and Complaints|
      #|Complaint \| OS- Cleaning|MFC - MITIE FM Compliments & Complaints Contract|


  ##Create table in this one to check the Quoting Levels
  @SC007 @T7 @Regression @Fullbillable @Old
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


##New Test Implemetations
  @SC007.1 @T8 @Regression @Fullbillable @New @AFP
  Scenario Outline:Validate Cost-Based Routing for Low-Value(<£500) WOs Without Approved Quotes
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User close the Quote window
    Then User click on LogNote Tab
    Then User Generate Lognote for "Quote Cancelled - Re-estimate"
    Then User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User click on Financials Tab
    And User fills Actual Stock as "100" and Actual labour as "100"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LognotesTab and check WO status and verify it is "AFP Review"
    Then User Switch to AFP invoice module software
    And User verify it is on AFPPreapproveTab
    And User select AFP catagory as "Variable"
    And User click on subcatagory and choose as "BAU"
    And User filter the work order
    And User verify intended WO is filtered and displayed
    And User close the AFP Module
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|



  @SC008 @T9 @Regression @MissingDocument @New
  Scenario Outline:Prevent Completion of WOs Missing Mandatory Documents
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on Financials Tab
    And User fills Actual Stock as "100" and Actual labour as "100"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on LogNote Tab
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User Refresh Work order
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LognotesTab and check WO status and verify it is "Completion Correction Required"
    And User click on "Completion Correction Required" lognote
    Then User fetch the message from lognote comment box and verify reason as ">Compliance Certificate - Fail - Required Document not found"
    Examples:
      |Problem|Contractor  |
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|



  @SC009 @T10 @Regression @Fullbillable @New @AFP
  Scenario Outline:Prevent Cost Edits After AFP Review to Enforce Financial Lockdown
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on Financials Tab
    And User fills Actual Stock as "100" and Actual labour as "100"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LognotesTab and check WO status and verify it is "AFP Review"
    And User click on Financials Tab
    Then User check in Financial Tab actual values is editable or not
    #AFP module steps
    Then User Switch to AFP invoice module software
    And User verify it is on AFPPreapproveTab
    And User select AFP catagory as "Variable"
    And User click on subcatagory and choose as "BAU"
    And User filter the work order
    And User verify intended WO is filtered and displayed
    And User close the AFP Module
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


  @SC010 @T11 @Regression @Fullbillable @New
  Scenario Outline:Lock Cost Edits Post-AFP Ready to Secure Final Financial Data
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LogNote Tab
    And User click on Financials Tab
    And User fills Actual Stock as "400" and Actual labour as "400"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LogNote Tab
    And User click on LognotesTab and check WO status and verify it is "Pre Invoice Audit"
    And User click on GeneralTab
    And User set WO status as "AFP Ready"
    And User click on LognotesTab and check WO status and verify it is "AFP Ready"
    And User click on Financials Tab
    Then User check in Financial Tab actual values is editable or not
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|

  #messgae verification at last  is pending
  @SC011 @T12 @T13 @Regression @Fullbillable @New
  Scenario Outline:Prevent WO Completion When Cost or Lognote is Missing on 100% Billable Orders AND Resolve Completion Correction by Adding Missing Actual Cost
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User Refresh Work order
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Completion Correction Required"
    And User click on "Completion Correction Required" lognote
    Then User fetch the message from lognote comment box and verify reason as "<Message>"
    And User switch to main window
    And User click on Financials Tab
    And User fills Actual Stock as "400" and Actual labour as "400"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on LogNote Tab
    And User click on LognotesTab and check WO status and verify it is "Work Order Complete"
    And User click on "Completion Correction Done" lognote
    ##Message to be verified
    Examples:
      |Problem|Contractor  |Repository|Message|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|>Actual Costs - Fail - Actual Costs are required and missing|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


 ##Pre existing Bug not working very well as Approve button not working
 #1 more test neede to be added if actual cost<500 it is not working in that scenario
  #Pre existing BAU bug as quote does not get approved from super user account
  @SC012 @T16 @Manual @Regression
  Scenario Outline:Route to Pre-Invoice Audit When Cost Exceeds Tolerance Limit on Approved Quote WHILE Actual Cost > (Quote + 10% capped at £100)
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "100" estimated material "100" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    #This step need to be removed and update with new method which is to switching the account
    And User approve the Quote


    #And User click on LogNote Tab
    #And On Lognote Page user check WO status as "L1 Quote Review "
    Then User Generate Lognote for "L1 Quote Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L2 Asset Team Quote Review"
    Then User Generate Lognote for "L2 Asset Team Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And On Lognote Page user check WO status as "L4 Quote Approval Required"
    Then User Generate Lognote for "L4 Quote Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User set WO status as "Quote Approved"
    And User Refresh Work order
    And User set WO status as "Work In Progress"
    And User Refresh Work order
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User click on Financials Tab
    And User fills Actual Stock as "250" and Actual labour as "251"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


  @SC012 @T17 @Regression @Fullbillable @New
  Scenario Outline:Reject Cost Entry on Non-Billable Work Orders and Enforce Fallback to Zero
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "<status>"
    And User Refresh Work order
    And User click on Financials Tab
    And User fills Actual Stock as "250" and Actual labour as "251"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "<status>"
    And User click on "WO Costs Updated" lognote
    Then User fetch the message form lognote comment box and verify cost has been increased from 0
    And User switch to main window
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on latest "WO Costs Updated" lognote
    Then User fetch the message form lognote comment box and verify cost has been reset to 0
    And User switch to main window
    And User click on Financials Tab
    And User verify the value of actualtab values as Actual stock "0.00" Actual labour "0.00" and Misc cost "0.00"
    Examples:
      |Problem|Contractor  |status|
      |Furniture \| Electrical|test painter 2 - test|Quote Required|
      #|Complaint \| OS- Waste |CWC - Cushman & Wakefield Compliments and Complaints|Comp Raised|

  @SC015 @T19 @Regression @Fullbillable @New
  Scenario Outline:Process Critical Work Orders Without Quote or Cost Using Preauthorised Workflow
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User Refresh Work order
    And User click on LogNote Tab
    And User Generate Lognote for "Preauthorised Critical Work Delivery Over £5K"
    And User make comment as "Emergency service require for testing"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User Refresh Work order
    And User set WO status as "Work Complete on Site"
    And User Refresh Work order
    And User click on Financials Tab
    And User fills Actual Stock as "250" and Actual labour as "251"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select repository as "<Repository>"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User set WO status as "Work Order Complete"
    And User Refresh Work order
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|

  @SC017 @T21 @Regression @Fullbillable @New
  Scenario Outline:Log Emergency Levels and Transition Crisis Work Orders to Normal Workflow
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User Refresh Work order
    And User click on LogNote Tab
    And User Generate Lognote for "Work Order Set to EXTREME"
    And User make comment as "It is mandatory for testing"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User Generate Lognote for "Incident Update"
    And User make comment as "Made safe"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    Examples:
      |Problem|Contractor  |
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


 #THis is the existing Bug not working very well....
  #SILPR:151 - PROJECTS Furniture Offshore Delivery(USed for testing)
  #CWR:1244 - Air Con | HS- Air Con Fault - Repair this one os working fine
  @TempAbortive
  Scenario Outline:Add abortive cost WO where already one abortive cost WO is logged
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on LogNote Tab
    And User Generate Lognote for "Cancel - Work no longer required"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User Refresh Work order
    Then Verify status as "Status: CANCELLED"
    And User click on LogNote Tab
    And User Generate Lognote for "Abortive Charges Required - Aborted Visit"
    And User make comment as "Engineer visited already Testing SP"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User check abortive WO is visible
    And User click on GeneralTab
    And User click on LogNote Tab
    And User Generate Lognote for "Abortive Charges Required - Aborted Visit"
    And User make comment as "Engineer visited already Testing SP"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on "Abortive Charges Required - Aborted Visit - Not Processed" lognote
    Examples:
      |Problem|Contractor  |
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|
      |Furniture Offshore Delivery|BOSR - Bates Office Services Ltd Reactive|
      #|Furniture Offshore Delivery|BOS_PROJ - Bates Office Services Ltd Projects|


