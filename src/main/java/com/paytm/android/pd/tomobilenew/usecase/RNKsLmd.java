package com.paytm.android.pd.tomobilenew.usecase;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RNKsLmd implements AfGFIA {
    @Override // com.paytm.android.pd.tomobilenew.usecase.AfGFIA
    public void aXYSYCVY(D7.RFQ3AA8 trace, HashMap map) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                trace.aXYSYCVY((String) entry.getKey(), (String) entry.getValue());
            }
        }
        trace.eszJ2B0a(true);
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.AfGFIA
    public D7.RFQ3AA8 eszJ2B0a(String groupName, String flowName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new D7.GU39Hcg(groupName, flowName));
        rfq3aa8AXYSYCVY.uTIfLNK0(groupName + "_" + flowName);
        return rfq3aa8AXYSYCVY;
    }
}
