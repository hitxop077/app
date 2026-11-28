package com.paytmbank.contactDiscovery;

import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.h;
import com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p072c8.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class h extends S {
    public static final boolean gmzPK(h hVar, View view, MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 1) {
            return false;
        }
        hVar.e();
        return false;
    }

    public final void e() {
        View currentFocus;
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (!inputMethodManager.isActive() || (currentFocus = getCurrentFocus()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public final void f() {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            contactInterfaceAXYSYCVY.sendCustomGTMEvents("mt_p2p_new_v99", "back_button_clicked", "", null, PxxW8Q1.qLLw0g(), xINpNt2d(), "PB_CONTACT_DISCOVERY");
        }
        e();
        onBackPressed();
    }

    public abstract p072c8.Gyx10a fdmP9GD();

    public final void g() {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            contactInterfaceAXYSYCVY.sendCustomGTMEvents("mt_p2p_new_v99", "help_clicked", "", null, PxxW8Q1.qLLw0g(), xINpNt2d(), "PB_CONTACT_DISCOVERY");
        }
    }

    public final void h() {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            contactInterfaceAXYSYCVY.sendCustomGTMEvents("mt_p2p_new_v99", GAConstants.SETTING_CLICKED, "", null, PxxW8Q1.qLLw0g(), xINpNt2d(), "PB_CONTACT_DISCOVERY");
        }
    }

    public final boolean i2VlO() {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        String stringFromGTM = contactInterfaceAXYSYCVY != null ? contactInterfaceAXYSYCVY.getStringFromGTM("pb_key_searchScreenKeyboardState", "GLOBAL:1,UPI:1,MOBILE:1,SCAN:1,BANK:1,CONTACT:1") : null;
        try {
            for (String str : (String[]) StringsKt.split$default((CharSequence) ((stringFromGTM == null || StringsKt.isBlank(stringFromGTM)) ? "GLOBAL:1,UPI:1,MOBILE:1,SCAN:1,BANK:1,CONTACT:1" : stringFromGTM), new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt.split$default((CharSequence) str, new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (Intrinsics.areEqual(strArr[0], fdmP9GD().name())) {
                    Integer numValueOf = Integer.valueOf(strArr[1]);
                    return numValueOf != null && numValueOf.intValue() == 1;
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public final void ldrPnFf5(PBAlphaNumericSearchView pBAlphaNumericSearchView) {
        if (pBAlphaNumericSearchView != null) {
            pBAlphaNumericSearchView.requestFocus();
            PxxW8Q1.zDWsfFRp(this, pBAlphaNumericSearchView.getEditText());
        }
    }

    public final void njNibPNp(Boolean bool, PBAlphaNumericSearchView et2) {
        Intrinsics.checkNotNullParameter(et2, "et");
        if (bool != null) {
            if (bool.booleanValue()) {
                ldrPnFf5(et2);
            }
        } else if (i2VlO()) {
            ldrPnFf5(et2);
        }
    }

    public final void vo5p9AUA(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: c8.ZIAa4n
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return h.gmzPK(this.njNibPNp, view2, motionEvent);
                }
            });
        }
    }

    public abstract String xINpNt2d();
}
