
Feature: Happy path scenarios
 #488
 #MFR:201458 - Air Con | HS- Air Con Fault - Repair
  #problem type has been changed update in every test except this one
  @SC001 @Regression @NI @I @History @T14 @Old
  Scenario Outline:Successfully Create and complete work order without Quote and actual cost and verify it goes to History.
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User set service type as "Non Billable"
    And User click on save button of General tab
    And User Refresh Work order
    And User set WO status as "Work In Progress"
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


  @SC007 @T7 @Regression @Fullbillable @Old
  Scenario Outline:Validate Mandatory Pre-Invoice Audit for High-Cost WOs Without Approved Quotes
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    Then User Switch to AFP invoice module software
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


  @SC003 @Regression @linkedWO @Old
  Scenario Outline: To Add Abortive Charges for a Cancelled Work Order
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Cancelled"
    And User click on save button of General tab
    And User Refresh Work order
    And User click on LogNote Tab
    And User Generate Lognote for "Abortive Charges Required - Aborted Visit"
    And User make comment as "Engineer visit not Require"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    And On Lognote Page user check WO status as "Abortive Costs Required"
    And User switch to main window
    And User click on GeneralTab
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on selected associated Work Order
    Examples:
      |Problem|Contractor  |
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|


    #refine pending
  @SC005 @Regression @linkedWO @remidial @Old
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
    And User click on save button of Work Order Creation page
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And User click on Financials Tab
    And User fills Actual Stock as "400" and Actual labour as "400"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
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
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    And User comeback on main Work Order page
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


  @SC004 @Regression @linkedWO @Old
  Scenario Outline:To generate /create 100%-Billable Remedial Work Order for PPM/Reactive Displine.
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
    And User click on save button of Work Order Creation page
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Pending Approval"
    And User click on save button of General tab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Pending Approval"
    And User click on GeneralTab
    And User click on LogNote Tab
    Then User Generate Lognote for "Remedial Recommendation Authorised"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User set WO status as "Work In Progress"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    And User comeback on main Work Order page
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


   #CWC:102 - Complaint | OS- Cleaning
  #MFC:2533 - Complaint | OS- Catering
  #MFC:2532 - Complaint | OS- Catering (Mitie)
  #developer working on oh misc cost issue DWP-12619
    #new scenario has been added by me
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




#######################################################################NEW############################################################################################################





  @SC007 @T8 @Regression @Fullbillable @New
  Scenario Outline:Validate Cost-Based Routing for Low-Value WOs Without Approved Quotes
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "AFP Review"
    Then User Switch to AFP invoice module software
    And User select AFP catagory
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|



  @SC008 @T9 @Regression @Fullbillable @New
  Scenario Outline:Validate Cost-Based Routing for Low-Value WOs Without Approved Quotes
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Completion Correction Required"
    And User click on "Completion Correction Required" lognote
    Then User fetch the message from lognote comment box and verify reason as ">Compliance Certificate - Fail - Required Document not found"
    Examples:
      |Problem|Contractor  |
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|



  @SC009 @T10 @Regression @Fullbillable @New
  Scenario Outline:Prevent Cost Edits After AFP Review to Enforce Financial Lockdown
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "AFP Review"
    And User click on Financials Tab
    Then User check in Financial Tab actual values is editable or not
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|


  @SC010 @T11 @Regression @Fullbillable @New
  Scenario Outline:Lock Cost Edits Post-AFP Ready to Secure Final Financial Data
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    And User click on GeneralTab
    And User set WO status as "AFP Ready"
    And User click on LogNote Tab
    And User click on Financials Tab
    Then User check in Financial Tab actual values is editable or not
    Examples:
      |Problem|Contractor  |Repository|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|

  #messgae verification at last  is pending
  @SC011 @T12 @T13 @Regression @Fullbillable @New
  Scenario Outline:Lock Cost Edits Post-AFP Ready to Secure Final Financial Data AND Resolve Completion Correction by Adding Missing Actual Cost
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "400" estimated material "400" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And On Lognote Page user check WO status as "Work Order Complete"
    And User click on "Completion Correction Done" lognote
    ##Message to be verified
    Examples:
      |Problem|Contractor  |Repository|Message|
      |Air Con \| HS- Air Con Fault - Repair|CWR - Cushman & Wakefield Reactive|Cushman & Wakefield|>Actual Costs - Fail - Actual Costs are required and missing|
      #|Air Con \| HS- Air Con Fault - Repair|MFR - MITIE FM Reactive|Mitie|

 #1 more test neede to be added if actual cost<500 it is not working in that scenario
  @SC012 @T16 @Regression @Fullbillable @New
  Scenario Outline:Route to Pre-Invoice Audit When Cost Exceeds Tolerance Limit on Approved Quote WHILE Actual Cost > (Quote + 10% capped at £100)
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "100" estimated material "100" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "L1 Quote Review "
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
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User Refresh Work order
    And User click on Financials Tab
    And User fills Actual Stock as "250" and Actual labour as "251"
    And User fills Actual time as "05" hours and "00" minutes
    And User Click on Financial Save Button
    And User click on GeneralTab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "WO Costs Updated"
     And User click on "WO Costs Updated" lognote
    Then User fetch the message form lognote comment box and verify cost has been increased from 0
    And User switch to main window
    And User click on GeneralTab
    And User click on LogNote Tab
    And User click on latest "WO Costs Updated" lognote
    Then User fetch the message form lognote comment box and verify cost has been reset to 0
    Examples:
      |Problem|Contractor  |
      |Furniture \| Electrical|test painter 2 - test|


  @SC015 @T19 @Regression @Fullbillable @New
  Scenario Outline:Process Critical Work Orders Without Quote or Cost Using Preauthorised Workflow
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User Refresh Work order
    And User click on LogNote Tab
    And User Generate Lognote for "Preauthorised Critical Work Delivery Over £5K"
    And User make comment as "Emergency service require"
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
    And User make comment as "It is mandatory"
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







#THinks to be needed to update




 #developer working on oh misc cost issue DWP-12619
  #One random pop up does appear #Vulnerable#add on is WO status changes added by me
  @SC006a  @Ignore
  Scenario Outline: TO Create Compliment WO on Concept
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "<Problem>","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LogNote Tab
    And User click on GeneralTab
    #And User click on WO Status tab and clear it
    #And User select option as "Work In Progress"
    #And User click on save button of General tab
    #And User click on LogNote Tab
    #And User click on GeneralTab
    #And User click on WO Status tab and clear it
    #And User select option as "Work Complete on Site"
    #And User click on save button of General tab
    #And User click on LogNote Tab
    #And User click on GeneralTab
    #And User click on WO Status tab and clear it
    #And User select option as "Work Order Complete"
    #And User click on save button of General tab
    Then Click On Mark Work Order As Complete
    And User checkValidation message appears
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on LogNote Tab
    Then User verify status as "Status: HISTORY-COMPLETE" from top right Status tab
    Examples:
      |Problem|Contractor  |
      |Compliment|CWC - Cushman & Wakefield Compliments and Complaints|


  #MFC:2532 - Complaint | OS- Catering (Mitie)
  @SC006  @Ignore
  Scenario: To create Complain Wo on Concept
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Complaint - ","TRC - Training Compliments & Complaints  Contract","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Comp Raised"
    And User click on GeneralTab
    And User click on AssignTab
    And User click on Assign Resource Tab
    And User assign "TRN0001 - Training" as Resources
    And User click on save and close Button of AssignResourceTab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Acknowledged"
    And User click on save button of General tab
    And User click on LognotesTab and check WO status and verify it is "Acknowledged"
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "In Progress"
    And User click on save button of General tab
    And User click on LognotesTab and check WO status and verify it is "In Progress"
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Resolved"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And Click On Mark Work Order As Complete
    And User checkValidation message appears
    And User click on LogNote Tab
    And User click on GeneralTab
    Then Verify status as "Status: HISTORY-COMPLETE"
