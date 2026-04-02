<?xml version="1.0" encoding="UTF-8"?>
<WebElementEntity>
   <description></description>
   <name>body_okay   okay        Please stand by Dis_5d51bf</name>
   <tag></tag>
   <elementGuidId>0403ee29-a0a1-4385-bc34-f2b14117c7d6</elementGuidId>
   <selectorCollection>
      <entry>
         <key>CSS</key>
         <value>body</value>
      </entry>
      <entry>
         <key>XPATH</key>
         <value>//body</value>
      </entry>
   </selectorCollection>
   <selectorMethod>XPATH</selectorMethod>
   <smartLocatorCollection>
      <entry>
         <key>SMART_LOCATOR</key>
         <value>body</value>
      </entry>
   </smartLocatorCollection>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>true</useRalativeImagePath>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>tag</name>
      <type>Main</type>
      <value>body</value>
      <webElementGuid>b099fa1c-3e69-477c-bd4c-a903a388fbd7</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>text</name>
      <type>Main</type>
      <value>
    	  okay   okay
        		Please stand by Disable/Enable Settings Log out   home Home search Search add_box Register assessment Reports APP CONFIGURATION campaign Broadcast Message receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid local_gas_stationFuelkeyboard_arrow_down  Sites  Links menu   brijeshadmin dikshakeyboard_arrow_down Locations>29750>Bank  DETAILS BANK CONTACT DELIVERY EMPLOYEES HOLIDAYS MARKET PLACE TIME Voice Call Notification   ACCOUNT DETAILS   RESET Bank Name: Aruba Bank  Bank Account Number: 2512000190  Enable Auto Bank-Out Amount  TIME SLOTS - AUTO BANK OUT  check_box_outline_blank 12:00 AMcheck_box_outline_blank 01:00 AMcheck_box_outline_blank 02:00 AMcheck_box_outline_blank 03:00 AMcheck_box_outline_blank 04:00 AMcheck_box_outline_blank 05:00 AMcheck_box_outline_blank 06:00 AMcheck_box_outline_blank 07:00 AMcheck_box_outline_blank 08:00 AMcheck_box_outline_blank 09:00 AMcheck_box_outline_blank 10:00 AMcheck_box_outline_blank 11:00 AMcheck_box_outline_blank 12:00 PMcheck_box_outline_blank 01:00 PMcheck_box_outline_blank 02:00 PMcheck_box_outline_blank 03:00 PMcheck_box_outline_blank 04:00 PMcheck_box_outline_blank 05:00 PMcheck_box 06:00 PMcheck_box_outline_blank 07:00 PMcheck_box_outline_blank 08:00 PMcheck_box_outline_blank 09:00 PMcheck_box_outline_blank 10:00 PMcheck_box_outline_blank 11:00 PM  SAVE   
  		var refTokUrl = &quot;/refreshToken&quot;;
var contSession = &quot;/continueSession&quot;;



 






 

  		
  		 
          window.getTimeSlotsUrl='https://stg-admin.pay.aw/titan-admin-services/admin/config/autoBankSlots/getAll';
          window.getOutletTimeSlotsUrl='https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/autoBank/getAll/';
          window.postOutletTimeSlotsUrl='https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/autoBank/addAll';
          window.getBankDetailUrl='https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/';
          window.addBankDetailUrl='https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/add/';
          window.resetBankDetailUrl = 'https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/reset/';
		  //Threshold AMount
		  window.PutThresholdToggle ='https://stg-vendor.pay.aw/titan-admin-services/merchant/config/bank/autoBankOutEnableDisable';
		  window.GetThresholdToggle ='https://stg-vendor.pay.aw/titan-admin-services/merchant/config/bank/autoBankOutEnableDisable';
         
  		
  		var mercid='29750';
  		var details='DETAILS';
  		var bank='BANK';
  		var catalogue='MARKET PLACE';
  		var contact='CONTACT';
  		var delivery='DELIVERY';
  		var employee='EMPLOYEES';
  		var holiday='HOLIDAYS';
  		var timings='TIME';
  		var charges='CHARGES';
  		var timings_Update='Time Slots Updated';
  		var account_number='Account Number is required';
  		var bank_details_reseted='Bank details reseted';
  		var bank_details_amount_update='Amount Updated Successfully';
  		var auto_bank_enabled='Auto Bank Enabled';
  		var auto_bank_disabled='Auto Bank Disabled';
		var voiceCallNotification='Voice Call Notification';
  		Vue.prototype.$http = axios;
  		window.vm_=new Vue({
  	        el: '#app',
  	        data :
  	        {   nav_par_active:'npv_search_vendor',
  	        	nav_child_active:'',
  	        	drawer: true, 
loading_dialog: false, 
debug: true,/* Common for all jsps */ 
contain: true,/* Common for all jsps */
valid_form: false,/* Common for all jsps */ 
loading_dialog: false,/*Common for all jsps */ 
error_dialog: false,/* Common for all jsps */
success_dialog: false,
error_message: &quot;&quot;,
Confirm_dialog:false,/* Common for all jsps */
success_message: &quot;&quot;, 
k1:&quot;E7AF91B45B2248408F6BB9578F8B6FB1&quot;,
k2:&quot;177269240322171a&quot;,
k3:&quot;6FE5808DC2D14BA99763978E4B19505C&quot;,
config_headers: { headers: {'Authorization': &quot;Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjY5NjAwNCwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJtbnkzZ0tXMG91NG1KRmdTb096OHlIbUtxUkUiLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.S9_r3AaSHksZ6YUAv05ffrXfL6WM_H_BQY9qMvDkvE-KVXX_exzhArz7k5TZXDDeU-MHSSZ2Ch1QuUoVqro1tJMQarQIjfUrSYyu-wNdeuXB94AJPXxRWynOaX3KpzyOFlREknQhHs4Li7YRnSOBDAXD5ehTW-XSISRafebkgpuULQyMu5jmDc51n3Fb5ZtL35x_Ho6-kAGev9p_vPWWkpDxSGEFD-BzZdW6Jz2rfiInf3Fm85RVSD9UcRRSCOuxrpYnSYT9SpfUVVbd0Ol6LPrQXLcpmfjPJgNA-AMkEWpgXTbJYk6hBhpfQHRhlDpuuaWxdh4Xde6uGFEcPzzP6Q&quot;}},
search:&quot;&quot;,
rt_time:null,
rt_proc:false,
time :61,
sheet :false,

  	        	bankTimings:[],
  	        	slectdTimings:[],
  	        	numberRules:[v => !!v || account_number],
				rules: {
					AmountRequired: (v) => !!v || 'Amount is required',
					AmountRule:
							v => !isNaN(parseFloat(v)) &amp;&amp; v >= 0 &amp;&amp; v != -0 || 'Enter Valid Amount',
				},
  	            activeTab:'/search/vendor/outlets/bank?queryString='+mercid,
  	            items: [
	      		  { text: details, link:'/search/vendor/outlets/details?queryString='+mercid},
	      		  { text: bank, link:'/search/vendor/outlets/bank?queryString='+mercid},
	      		 /*  { text: charges, link:'/search/vendor/outlets/charges?queryString='+mercid}, */
	      		  { text: contact, link:'/search/vendor/outlets/contact?queryString='+mercid},
	      		  { text: delivery, link:'/search/vendor/outlets/delivery?queryString='+mercid},
 	      	      { text: employee, link:'/search/vendor/outlets/employees?queryString='+mercid},
 	      	      { text: holiday, link:'/search/vendor/outlets/holiday?queryString='+mercid},
 	      	      { text: catalogue,link:'/search/vendor/outlets/catalogue?queryString='+mercid},
                  { text: timings, link:'/search/vendor/outlets/timings?queryString='+mercid},
					{ text: voiceCallNotification, link:'/search/vendor/voice/call/notification?queryString='+mercid}
	      	      ],
  	      	    Timedialog:false,
                dialog :false,
                selected_checkboxes:[],
                bankDetails:[],
                update_button:false,
                reset_button:false,
                value: false,
				toggleThresholdStatus:'',
				toggleThreshold:''
                },
  	       mounted: function ()
            {
              var vm = this;
              vm.$nextTick(function (){ document.getElementsByTagName(&quot;BODY&quot;)[0].style.display=&quot;block&quot;;vm.loading_dialog = true;});
              vm.getBanks();
  		    },
          });
  		
  	

id(&quot;pay-aw&quot;)/div[@class=&quot;application--wrap&quot;]/main[@class=&quot;v-content&quot;]/div[@class=&quot;v-content__wrap&quot;]/div[@class=&quot;container fluid&quot;]/div[@class=&quot;flex xs12 md12&quot;]/div[@class=&quot;v-card v-sheet theme--light&quot;]/div[@class=&quot;subheading pa-3 text-xs-center&quot;]/h5[1]</value>
      <webElementGuid>017ece78-30bf-4c0d-892e-821de440e4f2</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath</name>
      <type>Main</type>
      <value>/html[1]/body[1]</value>
      <webElementGuid>9e168f9f-b219-425c-8712-7beb1cd5813d</webElementGuid>
   </webElementProperties>
   <webElementXpaths>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:position</name>
      <type>Main</type>
      <value>//body</value>
      <webElementGuid>9a2975c2-d7af-419f-899d-474557106746</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:customAttributes</name>
      <type>Main</type>
      <value>//body[(text() = concat(&quot;
    	  okay   okay
        		Please stand by Disable/Enable Settings Log out   home Home search Search add_box Register assessment Reports APP CONFIGURATION campaign Broadcast Message receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid local_gas_stationFuelkeyboard_arrow_down  Sites  Links menu   brijeshadmin dikshakeyboard_arrow_down Locations>29750>Bank  DETAILS BANK CONTACT DELIVERY EMPLOYEES HOLIDAYS MARKET PLACE TIME Voice Call Notification   ACCOUNT DETAILS   RESET Bank Name: Aruba Bank  Bank Account Number: 2512000190  Enable Auto Bank-Out Amount  TIME SLOTS - AUTO BANK OUT  check_box_outline_blank 12:00 AMcheck_box_outline_blank 01:00 AMcheck_box_outline_blank 02:00 AMcheck_box_outline_blank 03:00 AMcheck_box_outline_blank 04:00 AMcheck_box_outline_blank 05:00 AMcheck_box_outline_blank 06:00 AMcheck_box_outline_blank 07:00 AMcheck_box_outline_blank 08:00 AMcheck_box_outline_blank 09:00 AMcheck_box_outline_blank 10:00 AMcheck_box_outline_blank 11:00 AMcheck_box_outline_blank 12:00 PMcheck_box_outline_blank 01:00 PMcheck_box_outline_blank 02:00 PMcheck_box_outline_blank 03:00 PMcheck_box_outline_blank 04:00 PMcheck_box_outline_blank 05:00 PMcheck_box 06:00 PMcheck_box_outline_blank 07:00 PMcheck_box_outline_blank 08:00 PMcheck_box_outline_blank 09:00 PMcheck_box_outline_blank 10:00 PMcheck_box_outline_blank 11:00 PM  SAVE   
  		var refTokUrl = &quot;/refreshToken&quot;;
var contSession = &quot;/continueSession&quot;;



 






 

  		
  		 
          window.getTimeSlotsUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/config/autoBankSlots/getAll&quot; , &quot;'&quot; , &quot;;
          window.getOutletTimeSlotsUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/autoBank/getAll/&quot; , &quot;'&quot; , &quot;;
          window.postOutletTimeSlotsUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/autoBank/addAll&quot; , &quot;'&quot; , &quot;;
          window.getBankDetailUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/&quot; , &quot;'&quot; , &quot;;
          window.addBankDetailUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/add/&quot; , &quot;'&quot; , &quot;;
          window.resetBankDetailUrl = &quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/reset/&quot; , &quot;'&quot; , &quot;;
		  //Threshold AMount
		  window.PutThresholdToggle =&quot; , &quot;'&quot; , &quot;https://stg-vendor.pay.aw/titan-admin-services/merchant/config/bank/autoBankOutEnableDisable&quot; , &quot;'&quot; , &quot;;
		  window.GetThresholdToggle =&quot; , &quot;'&quot; , &quot;https://stg-vendor.pay.aw/titan-admin-services/merchant/config/bank/autoBankOutEnableDisable&quot; , &quot;'&quot; , &quot;;
         
  		
  		var mercid=&quot; , &quot;'&quot; , &quot;29750&quot; , &quot;'&quot; , &quot;;
  		var details=&quot; , &quot;'&quot; , &quot;DETAILS&quot; , &quot;'&quot; , &quot;;
  		var bank=&quot; , &quot;'&quot; , &quot;BANK&quot; , &quot;'&quot; , &quot;;
  		var catalogue=&quot; , &quot;'&quot; , &quot;MARKET PLACE&quot; , &quot;'&quot; , &quot;;
  		var contact=&quot; , &quot;'&quot; , &quot;CONTACT&quot; , &quot;'&quot; , &quot;;
  		var delivery=&quot; , &quot;'&quot; , &quot;DELIVERY&quot; , &quot;'&quot; , &quot;;
  		var employee=&quot; , &quot;'&quot; , &quot;EMPLOYEES&quot; , &quot;'&quot; , &quot;;
  		var holiday=&quot; , &quot;'&quot; , &quot;HOLIDAYS&quot; , &quot;'&quot; , &quot;;
  		var timings=&quot; , &quot;'&quot; , &quot;TIME&quot; , &quot;'&quot; , &quot;;
  		var charges=&quot; , &quot;'&quot; , &quot;CHARGES&quot; , &quot;'&quot; , &quot;;
  		var timings_Update=&quot; , &quot;'&quot; , &quot;Time Slots Updated&quot; , &quot;'&quot; , &quot;;
  		var account_number=&quot; , &quot;'&quot; , &quot;Account Number is required&quot; , &quot;'&quot; , &quot;;
  		var bank_details_reseted=&quot; , &quot;'&quot; , &quot;Bank details reseted&quot; , &quot;'&quot; , &quot;;
  		var bank_details_amount_update=&quot; , &quot;'&quot; , &quot;Amount Updated Successfully&quot; , &quot;'&quot; , &quot;;
  		var auto_bank_enabled=&quot; , &quot;'&quot; , &quot;Auto Bank Enabled&quot; , &quot;'&quot; , &quot;;
  		var auto_bank_disabled=&quot; , &quot;'&quot; , &quot;Auto Bank Disabled&quot; , &quot;'&quot; , &quot;;
		var voiceCallNotification=&quot; , &quot;'&quot; , &quot;Voice Call Notification&quot; , &quot;'&quot; , &quot;;
  		Vue.prototype.$http = axios;
  		window.vm_=new Vue({
  	        el: &quot; , &quot;'&quot; , &quot;#app&quot; , &quot;'&quot; , &quot;,
  	        data :
  	        {   nav_par_active:&quot; , &quot;'&quot; , &quot;npv_search_vendor&quot; , &quot;'&quot; , &quot;,
  	        	nav_child_active:&quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
  	        	drawer: true, 
loading_dialog: false, 
debug: true,/* Common for all jsps */ 
contain: true,/* Common for all jsps */
valid_form: false,/* Common for all jsps */ 
loading_dialog: false,/*Common for all jsps */ 
error_dialog: false,/* Common for all jsps */
success_dialog: false,
error_message: &quot;&quot;,
Confirm_dialog:false,/* Common for all jsps */
success_message: &quot;&quot;, 
k1:&quot;E7AF91B45B2248408F6BB9578F8B6FB1&quot;,
k2:&quot;177269240322171a&quot;,
k3:&quot;6FE5808DC2D14BA99763978E4B19505C&quot;,
config_headers: { headers: {&quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot;Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjY5NjAwNCwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJtbnkzZ0tXMG91NG1KRmdTb096OHlIbUtxUkUiLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.S9_r3AaSHksZ6YUAv05ffrXfL6WM_H_BQY9qMvDkvE-KVXX_exzhArz7k5TZXDDeU-MHSSZ2Ch1QuUoVqro1tJMQarQIjfUrSYyu-wNdeuXB94AJPXxRWynOaX3KpzyOFlREknQhHs4Li7YRnSOBDAXD5ehTW-XSISRafebkgpuULQyMu5jmDc51n3Fb5ZtL35x_Ho6-kAGev9p_vPWWkpDxSGEFD-BzZdW6Jz2rfiInf3Fm85RVSD9UcRRSCOuxrpYnSYT9SpfUVVbd0Ol6LPrQXLcpmfjPJgNA-AMkEWpgXTbJYk6hBhpfQHRhlDpuuaWxdh4Xde6uGFEcPzzP6Q&quot;}},
search:&quot;&quot;,
rt_time:null,
rt_proc:false,
time :61,
sheet :false,

  	        	bankTimings:[],
  	        	slectdTimings:[],
  	        	numberRules:[v => !!v || account_number],
				rules: {
					AmountRequired: (v) => !!v || &quot; , &quot;'&quot; , &quot;Amount is required&quot; , &quot;'&quot; , &quot;,
					AmountRule:
							v => !isNaN(parseFloat(v)) &amp;&amp; v >= 0 &amp;&amp; v != -0 || &quot; , &quot;'&quot; , &quot;Enter Valid Amount&quot; , &quot;'&quot; , &quot;,
				},
  	            activeTab:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot;+mercid,
  	            items: [
	      		  { text: details, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/details?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
	      		  { text: bank, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
	      		 /*  { text: charges, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/charges?queryString=&quot; , &quot;'&quot; , &quot;+mercid}, */
	      		  { text: contact, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/contact?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
	      		  { text: delivery, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/delivery?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
 	      	      { text: employee, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/employees?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
 	      	      { text: holiday, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/holiday?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
 	      	      { text: catalogue,link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/catalogue?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
                  { text: timings, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/timings?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
					{ text: voiceCallNotification, link:&quot; , &quot;'&quot; , &quot;/search/vendor/voice/call/notification?queryString=&quot; , &quot;'&quot; , &quot;+mercid}
	      	      ],
  	      	    Timedialog:false,
                dialog :false,
                selected_checkboxes:[],
                bankDetails:[],
                update_button:false,
                reset_button:false,
                value: false,
				toggleThresholdStatus:&quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
				toggleThreshold:&quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;
                },
  	       mounted: function ()
            {
              var vm = this;
              vm.$nextTick(function (){ document.getElementsByTagName(&quot;BODY&quot;)[0].style.display=&quot;block&quot;;vm.loading_dialog = true;});
              vm.getBanks();
  		    },
          });
  		
  	

id(&quot;pay-aw&quot;)/div[@class=&quot;application--wrap&quot;]/main[@class=&quot;v-content&quot;]/div[@class=&quot;v-content__wrap&quot;]/div[@class=&quot;container fluid&quot;]/div[@class=&quot;flex xs12 md12&quot;]/div[@class=&quot;v-card v-sheet theme--light&quot;]/div[@class=&quot;subheading pa-3 text-xs-center&quot;]/h5[1]&quot;) or . = concat(&quot;
    	  okay   okay
        		Please stand by Disable/Enable Settings Log out   home Home search Search add_box Register assessment Reports APP CONFIGURATION campaign Broadcast Message receipt News Center info Bank Info panorama Banners stay_current_portraitCategorieskeyboard_arrow_down  Food  Shop  Event account_balance_wallet Partner Wallet stay_current_portraitRechargekeyboard_arrow_down  Data Bundles  Prepaid local_gas_stationFuelkeyboard_arrow_down  Sites  Links menu   brijeshadmin dikshakeyboard_arrow_down Locations>29750>Bank  DETAILS BANK CONTACT DELIVERY EMPLOYEES HOLIDAYS MARKET PLACE TIME Voice Call Notification   ACCOUNT DETAILS   RESET Bank Name: Aruba Bank  Bank Account Number: 2512000190  Enable Auto Bank-Out Amount  TIME SLOTS - AUTO BANK OUT  check_box_outline_blank 12:00 AMcheck_box_outline_blank 01:00 AMcheck_box_outline_blank 02:00 AMcheck_box_outline_blank 03:00 AMcheck_box_outline_blank 04:00 AMcheck_box_outline_blank 05:00 AMcheck_box_outline_blank 06:00 AMcheck_box_outline_blank 07:00 AMcheck_box_outline_blank 08:00 AMcheck_box_outline_blank 09:00 AMcheck_box_outline_blank 10:00 AMcheck_box_outline_blank 11:00 AMcheck_box_outline_blank 12:00 PMcheck_box_outline_blank 01:00 PMcheck_box_outline_blank 02:00 PMcheck_box_outline_blank 03:00 PMcheck_box_outline_blank 04:00 PMcheck_box_outline_blank 05:00 PMcheck_box 06:00 PMcheck_box_outline_blank 07:00 PMcheck_box_outline_blank 08:00 PMcheck_box_outline_blank 09:00 PMcheck_box_outline_blank 10:00 PMcheck_box_outline_blank 11:00 PM  SAVE   
  		var refTokUrl = &quot;/refreshToken&quot;;
var contSession = &quot;/continueSession&quot;;



 






 

  		
  		 
          window.getTimeSlotsUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/config/autoBankSlots/getAll&quot; , &quot;'&quot; , &quot;;
          window.getOutletTimeSlotsUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/autoBank/getAll/&quot; , &quot;'&quot; , &quot;;
          window.postOutletTimeSlotsUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/autoBank/addAll&quot; , &quot;'&quot; , &quot;;
          window.getBankDetailUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/&quot; , &quot;'&quot; , &quot;;
          window.addBankDetailUrl=&quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/add/&quot; , &quot;'&quot; , &quot;;
          window.resetBankDetailUrl = &quot; , &quot;'&quot; , &quot;https://stg-admin.pay.aw/titan-admin-services/admin/merchant/search/outlet/bankDetails/reset/&quot; , &quot;'&quot; , &quot;;
		  //Threshold AMount
		  window.PutThresholdToggle =&quot; , &quot;'&quot; , &quot;https://stg-vendor.pay.aw/titan-admin-services/merchant/config/bank/autoBankOutEnableDisable&quot; , &quot;'&quot; , &quot;;
		  window.GetThresholdToggle =&quot; , &quot;'&quot; , &quot;https://stg-vendor.pay.aw/titan-admin-services/merchant/config/bank/autoBankOutEnableDisable&quot; , &quot;'&quot; , &quot;;
         
  		
  		var mercid=&quot; , &quot;'&quot; , &quot;29750&quot; , &quot;'&quot; , &quot;;
  		var details=&quot; , &quot;'&quot; , &quot;DETAILS&quot; , &quot;'&quot; , &quot;;
  		var bank=&quot; , &quot;'&quot; , &quot;BANK&quot; , &quot;'&quot; , &quot;;
  		var catalogue=&quot; , &quot;'&quot; , &quot;MARKET PLACE&quot; , &quot;'&quot; , &quot;;
  		var contact=&quot; , &quot;'&quot; , &quot;CONTACT&quot; , &quot;'&quot; , &quot;;
  		var delivery=&quot; , &quot;'&quot; , &quot;DELIVERY&quot; , &quot;'&quot; , &quot;;
  		var employee=&quot; , &quot;'&quot; , &quot;EMPLOYEES&quot; , &quot;'&quot; , &quot;;
  		var holiday=&quot; , &quot;'&quot; , &quot;HOLIDAYS&quot; , &quot;'&quot; , &quot;;
  		var timings=&quot; , &quot;'&quot; , &quot;TIME&quot; , &quot;'&quot; , &quot;;
  		var charges=&quot; , &quot;'&quot; , &quot;CHARGES&quot; , &quot;'&quot; , &quot;;
  		var timings_Update=&quot; , &quot;'&quot; , &quot;Time Slots Updated&quot; , &quot;'&quot; , &quot;;
  		var account_number=&quot; , &quot;'&quot; , &quot;Account Number is required&quot; , &quot;'&quot; , &quot;;
  		var bank_details_reseted=&quot; , &quot;'&quot; , &quot;Bank details reseted&quot; , &quot;'&quot; , &quot;;
  		var bank_details_amount_update=&quot; , &quot;'&quot; , &quot;Amount Updated Successfully&quot; , &quot;'&quot; , &quot;;
  		var auto_bank_enabled=&quot; , &quot;'&quot; , &quot;Auto Bank Enabled&quot; , &quot;'&quot; , &quot;;
  		var auto_bank_disabled=&quot; , &quot;'&quot; , &quot;Auto Bank Disabled&quot; , &quot;'&quot; , &quot;;
		var voiceCallNotification=&quot; , &quot;'&quot; , &quot;Voice Call Notification&quot; , &quot;'&quot; , &quot;;
  		Vue.prototype.$http = axios;
  		window.vm_=new Vue({
  	        el: &quot; , &quot;'&quot; , &quot;#app&quot; , &quot;'&quot; , &quot;,
  	        data :
  	        {   nav_par_active:&quot; , &quot;'&quot; , &quot;npv_search_vendor&quot; , &quot;'&quot; , &quot;,
  	        	nav_child_active:&quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
  	        	drawer: true, 
loading_dialog: false, 
debug: true,/* Common for all jsps */ 
contain: true,/* Common for all jsps */
valid_form: false,/* Common for all jsps */ 
loading_dialog: false,/*Common for all jsps */ 
error_dialog: false,/* Common for all jsps */
success_dialog: false,
error_message: &quot;&quot;,
Confirm_dialog:false,/* Common for all jsps */
success_message: &quot;&quot;, 
k1:&quot;E7AF91B45B2248408F6BB9578F8B6FB1&quot;,
k2:&quot;177269240322171a&quot;,
k3:&quot;6FE5808DC2D14BA99763978E4B19505C&quot;,
config_headers: { headers: {&quot; , &quot;'&quot; , &quot;Authorization&quot; , &quot;'&quot; , &quot;: &quot;Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJjdXN0b21lclR5cGUiOm51bGwsInVzZXJfbmFtZSI6ImJsYXZ1QHNldGFyLmF3Iiwic2NvcGUiOlsiVElUQU4iXSwibGFuZ3VhZ2UiOiJFTiIsImV4cCI6MTc3MjY5NjAwNCwiYXV0aG9yaXRpZXMiOlsiUk9MRV9BRE1JTiJdLCJqdGkiOiJtbnkzZ0tXMG91NG1KRmdTb096OHlIbUtxUkUiLCJjbGllbnRfaWQiOiJ0aXRhbi1hZG1pbi1wb3J0YWwifQ.S9_r3AaSHksZ6YUAv05ffrXfL6WM_H_BQY9qMvDkvE-KVXX_exzhArz7k5TZXDDeU-MHSSZ2Ch1QuUoVqro1tJMQarQIjfUrSYyu-wNdeuXB94AJPXxRWynOaX3KpzyOFlREknQhHs4Li7YRnSOBDAXD5ehTW-XSISRafebkgpuULQyMu5jmDc51n3Fb5ZtL35x_Ho6-kAGev9p_vPWWkpDxSGEFD-BzZdW6Jz2rfiInf3Fm85RVSD9UcRRSCOuxrpYnSYT9SpfUVVbd0Ol6LPrQXLcpmfjPJgNA-AMkEWpgXTbJYk6hBhpfQHRhlDpuuaWxdh4Xde6uGFEcPzzP6Q&quot;}},
search:&quot;&quot;,
rt_time:null,
rt_proc:false,
time :61,
sheet :false,

  	        	bankTimings:[],
  	        	slectdTimings:[],
  	        	numberRules:[v => !!v || account_number],
				rules: {
					AmountRequired: (v) => !!v || &quot; , &quot;'&quot; , &quot;Amount is required&quot; , &quot;'&quot; , &quot;,
					AmountRule:
							v => !isNaN(parseFloat(v)) &amp;&amp; v >= 0 &amp;&amp; v != -0 || &quot; , &quot;'&quot; , &quot;Enter Valid Amount&quot; , &quot;'&quot; , &quot;,
				},
  	            activeTab:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot;+mercid,
  	            items: [
	      		  { text: details, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/details?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
	      		  { text: bank, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/bank?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
	      		 /*  { text: charges, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/charges?queryString=&quot; , &quot;'&quot; , &quot;+mercid}, */
	      		  { text: contact, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/contact?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
	      		  { text: delivery, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/delivery?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
 	      	      { text: employee, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/employees?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
 	      	      { text: holiday, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/holiday?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
 	      	      { text: catalogue,link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/catalogue?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
                  { text: timings, link:&quot; , &quot;'&quot; , &quot;/search/vendor/outlets/timings?queryString=&quot; , &quot;'&quot; , &quot;+mercid},
					{ text: voiceCallNotification, link:&quot; , &quot;'&quot; , &quot;/search/vendor/voice/call/notification?queryString=&quot; , &quot;'&quot; , &quot;+mercid}
	      	      ],
  	      	    Timedialog:false,
                dialog :false,
                selected_checkboxes:[],
                bankDetails:[],
                update_button:false,
                reset_button:false,
                value: false,
				toggleThresholdStatus:&quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;,
				toggleThreshold:&quot; , &quot;'&quot; , &quot;&quot; , &quot;'&quot; , &quot;
                },
  	       mounted: function ()
            {
              var vm = this;
              vm.$nextTick(function (){ document.getElementsByTagName(&quot;BODY&quot;)[0].style.display=&quot;block&quot;;vm.loading_dialog = true;});
              vm.getBanks();
  		    },
          });
  		
  	

id(&quot;pay-aw&quot;)/div[@class=&quot;application--wrap&quot;]/main[@class=&quot;v-content&quot;]/div[@class=&quot;v-content__wrap&quot;]/div[@class=&quot;container fluid&quot;]/div[@class=&quot;flex xs12 md12&quot;]/div[@class=&quot;v-card v-sheet theme--light&quot;]/div[@class=&quot;subheading pa-3 text-xs-center&quot;]/h5[1]&quot;))]</value>
      <webElementGuid>9a1cb172-62e6-47b7-9ae4-ab50978a0550</webElementGuid>
   </webElementXpaths>
</WebElementEntity>
