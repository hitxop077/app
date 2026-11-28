package Jf;

import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LksRT6 {
    public static final LksRT6 eszJ2B0a = new LksRT6();

    public final CWlPQz9u.MY3jR aXYSYCVY(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        Object mobileAppData = aAnYcst.getMobileAppData();
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        if (cWlPQz9u != null) {
            return cWlPQz9u.getDetails();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r6.equals("TERMINAL_FINAL") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r6.equals("POLL_UPDATE") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008a, code lost:
    
        if (r6.equals("FULL_PENDING") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
    
        if (r2 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0095, code lost:
    
        if (r2.isEmpty() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
    
        Jf.H8UuVVi.eszJ2B0a.eszJ2B0a(Jf.XR9Xco.TERMINAL);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.one97.paytm.pluginupi.common.model.AAnYcst eszJ2B0a(net.one97.paytm.pluginupi.common.model.AAnYcst r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "tier"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u$MY3jR r0 = r4.aXYSYCVY(r5)
            if (r0 != 0) goto L12
            goto L8c
        L12:
            java.lang.String r1 = r0.getStatus()
            if (r1 == 0) goto L21
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r1 = r1.toString()
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 != 0) goto L26
            java.lang.String r1 = ""
        L26:
            java.util.List r2 = r0.getCtasList()
            int r3 = r6.hashCode()
            switch(r3) {
                case -1555245113: goto L84;
                case -61917879: goto L7b;
                case 269598762: goto L3b;
                case 909238739: goto L32;
                default: goto L31;
            }
        L31:
            goto L8c
        L32:
            java.lang.String r0 = "TERMINAL_FINAL"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L8d
            goto L8c
        L3b:
            java.lang.String r3 = "SUMMARY_SUCCESS"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L44
            goto L8c
        L44:
            Ef.Lx1jI r6 = Ef.Lx1jI.SUCCESS
            java.lang.String r6 = r6.getValue()
            r3 = 1
            boolean r6 = kotlin.text.StringsKt.equals(r1, r6, r3)
            if (r6 == 0) goto L8c
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L5d
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L5c
            goto L5d
        L5c:
            return r5
        L5d:
            net.one97.paytm.moneytransfer.postpayment.orchestration.PpsSummarySuccessDefaultCtaProvider r6 = net.one97.paytm.moneytransfer.postpayment.orchestration.PpsSummarySuccessDefaultCtaProvider.eszJ2B0a
            java.util.List r6 = r6.eszJ2B0a()
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L8c
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r6)
            r0.setCtasList(r1)
            Jf.H8UuVVi r6 = Jf.H8UuVVi.eszJ2B0a
            Jf.XR9Xco r0 = Jf.XR9Xco.GTM_DEFAULT
            r6.eszJ2B0a(r0)
            return r5
        L7b:
            java.lang.String r0 = "POLL_UPDATE"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L8d
            goto L8c
        L84:
            java.lang.String r0 = "FULL_PENDING"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L8d
        L8c:
            return r5
        L8d:
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L9f
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L98
            goto L9f
        L98:
            Jf.H8UuVVi r6 = Jf.H8UuVVi.eszJ2B0a
            Jf.XR9Xco r0 = Jf.XR9Xco.TERMINAL
            r6.eszJ2B0a(r0)
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Jf.LksRT6.eszJ2B0a(net.one97.paytm.pluginupi.common.model.AAnYcst, java.lang.String):net.one97.paytm.pluginupi.common.model.AAnYcst");
    }
}
