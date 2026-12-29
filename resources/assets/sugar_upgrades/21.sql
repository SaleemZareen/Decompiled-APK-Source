update hkbaccount set acctype = "Cash" where acctype isnull;
update hkbaccount set acctype = "Person" where acctype = "Person/Other";