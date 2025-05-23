
Feature: Happy path scenarios
 #488
 #MFR:201458 - Air Con | HS- Air Con Fault - Repair
  #problem type has been changed update in every test except this one
  @SC001 @Regression @CoreNI
  Scenario Outline:To generate /create Non-Billable Work Order under 500.
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair","<contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User issue quote of <500 pounds
    And User approve the Quote
    And On Lognote Page user check WO status as "L2 Asset Team Quote Review"
    Then User Generate Lognote for "L2 Asset Team Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And On Lognote Page user check WO status as "L4 Quote Approval Required"
    Then User Generate Lognote for "L4 Quote Review Complete"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select reposiratory as "Cushman & Wakefield"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    #And User click on Financials Tab
    #And User fills Actual Stock as "100" and Actual labour as "100"
    #And User Click on Financial Save Button
    #And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work In Progress"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Complete on Site"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on save button of General tab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    And User click on save button of General tab
    Then Click On Mark Work Order As Complete
    And User checkValidation message appears
    And User click on LogNote Tab
    And User click on GeneralTab
    And Verify status as "Status: HISTORY-COMPLETE"
    Examples:
      |contractor  |
      |CWR - Cushman & Wakefield Reactive|
      |MFR - MITIE FM Reactive           |

  @SC007 @Regression @CoreI
   Scenario Outline:To generate /create Non-Billable Work Order under 500 for CoreI.
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","<contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User create billable quote requested by "Ravi Somayajula"
    And issue quote with  estimated labour "100" estimated material "100" and estimated time" 05" hours and "00" minutes
    And User issue the Quote
    And User approve the Quote
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work In Progress"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Complete on Site"
    And User click on save button of General tab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select reposiratory as "Mitie"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User Generate Lognote for "Zero Value"
    And User click on Save and close Button of LognoteTab
    #And Click On Mark Work Order As Complete
    #And User checkValidation message appears
    #And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And Verify status as "Status: HISTORY-COMPLETE"
    Examples:
      | contractor |
      |MFR - MITIE FM Reactive|


  @SC002 @Regression @CoreNI
  Scenario Outline:To generate/Create 100%-Billable Work Order
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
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
    And User click on LogNote Tab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select reposiratory as "Cushman & Wakefield"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Complete on Site"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    Then User Switch to AFP invoice module software
    Examples:
      |Contractor  |
      |CWR - Cushman & Wakefield Reactive|



  @SC003 @Regression
  Scenario Outline: To Add Abortive Charges for a Cancelled Work Order
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Cancelled"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on LogNote Tab
    And User Generate Lognote for "Abortive Charges Required - Aborted Visit"
    And User make comment as "Engineer visit not Require"
    And User click on Save and close Button of LognoteTab
    And User click on GeneralTab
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
      | Contractor |
      |CWR - Cushman & Wakefield Reactive|

  #One random pop up does appear #Vulnerable#add on is WO status changes added by me
  @SC006a @Regression
  Scenario: TO Create Compliment WO on Concept
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Compliment - ","test painter 2 - test","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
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

  @SC006 @Regression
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


    #new scenario has been added by me
  @SC012 @Regression
    Scenario: Create complaint of catering Mitie
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Complaint | OS- Catering (Mitie) - ","MFC - MITIE FM Compliments & Complaints Contract","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Non Billable" credentials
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
    And User click on LognotesTab and check WO status and verify it is "Resolved"
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    Then Verify status as "Status: HISTORY-COMPLETE"



  @SC005 @Regression
  Scenario Outline: To create CallOff Work Order and send that Order to Pre invoice Audit
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on Associate Work Orders Tab
    And User click on Link New Work Order Tab
    And User create new Log off Work Order
    And User put problem type as "Air Con | HS- Air Con Fault - Repair -"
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
    And User click on LogNote Tab
    And User click on Documents Tab
    And User fill WO details as "Air Con | HS- Air Con Fault - Repair - " class as "Completion Certificates" and Sub class as "Completion Certificates"
    And Select reposiratory as "Cushman & Wakefield"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Complete on Site"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    And User comeback on main Work Order page
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    Examples:
      | Contractor |
      |CWR - Cushman & Wakefield Reactive|

  @SC004 @Regression @Temp
  Scenario Outline:To generate /create 100%-Billable Remedial Work Order for PPM/Reactive Displine.
    Given User lands on MainPage
    When User click on Work Order Management Tab
    And User click on AdvancedHelpDesk and create new WO with "Air Con | HS- Air Con Fault - Repair - ","<Contractor>","620011 - Stratford Jubilee House","3 - 3rd Floor - 620011-426","Email - Other","Billable at 100%" credentials
    And User click on LognotesTab and check WO status and verify it is "Quote Required"
    And User click on GeneralTab
    And User click on Associate Work Orders Tab
    And User click on Link New Work Order Tab
    And  User create New WorkOrder
    And User put problem type as "Air Con | HS- Air Con Fault - Repair -"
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
    And Select reposiratory as "Cushman & Wakefield"
    And User Upload document
    And User click on Save and close Button of DocumentTab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Complete on Site"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on WO Status tab and clear it
    And User select option as "Work Order Complete"
    And User click on save button of General tab
    And User click on LogNote Tab
    And User click on GeneralTab
    And User click on LogNote Tab
    And On Lognote Page user check WO status as "Pre Invoice Audit"
    And User comeback on main Work Order page
    And User click on LogNote Tab
    And User click on Associate Work Orders Tab
    And User verify Associate Work Order is Displayed
    And User click on Associated linked Work Order
    And User click on associated Word Oder Edit button
    Examples:
      | Contractor |
      |CWR - Cushman & Wakefield Reactive|