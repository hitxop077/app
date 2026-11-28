package com.paytmbank.contactDiscovery;

import android.app.Application;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import p072c8.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class Z extends V {
    public HashMap vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.vo5p9AUA = new HashMap();
    }

    public static /* synthetic */ void q621agW(Z z10, String str, String str2, String str3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendGATags");
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        z10.wsnPLH(str, str2, str3);
    }

    public final HashMap hdY4U1I() {
        return this.vo5p9AUA;
    }

    public final void mdZSo(String event_action, ArrayList labels, String screen_name) {
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screen_name, "screen_name");
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            contactInterfaceAXYSYCVY.sendNewCustomGTMEventsWithMultipleLabel(PxxW8Q1.qLLw0g(), "mt_p2p_new_v99", event_action, labels, "", screen_name, "PB_CONTACT_DISCOVERY");
        }
    }

    public final void wsnPLH(String event_action, String screen_name, String label) {
        Intrinsics.checkNotNullParameter(event_action, "event_action");
        Intrinsics.checkNotNullParameter(screen_name, "screen_name");
        Intrinsics.checkNotNullParameter(label, "label");
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            contactInterfaceAXYSYCVY.sendCustomGTMEvents("mt_p2p_new_v99", event_action, label, null, PxxW8Q1.qLLw0g(), screen_name, "PB_CONTACT_DISCOVERY");
        }
    }
}
