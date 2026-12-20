package org.example.lr7;

public record ReceptionRequest(boolean supplierValid, boolean invoiceValid,
                               boolean datesValid, boolean spaceAvailable) {}
