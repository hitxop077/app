package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class V5yw5Kcl {
    public static final void aXYSYCVY(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public static final void dUI84(Group group, final Function1 listener) {
        Intrinsics.checkNotNullParameter(group, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int[] referencedIds = group.getReferencedIds();
        Intrinsics.checkNotNullExpressionValue(referencedIds, "getReferencedIds(...)");
        for (int i10 : referencedIds) {
            group.getRootView().findViewById(i10).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.Kr9FU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    V5yw5Kcl.jAM6dcNA(listener, view);
                }
            });
        }
    }

    public static final void eLbhX59K(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || StringsKt.isBlank(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    public static final String eszJ2B0a(String str) {
        if (str == null) {
            return "";
        }
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str == null) {
            return "";
        }
        String str2 = "₹" + str;
        return str2 == null ? "" : str2;
    }

    public static final void ivfTYNl(TextView textView, String str, String str2, String label) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            if ((str != null && !StringsKt.isBlank(str)) || str2 == null || StringsKt.isBlank(str2) || StringsKt.toDoubleOrNull(str2) == null) {
                return;
            }
            textView.setText(label);
            return;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(str);
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(str2);
        if (doubleOrNull == null || doubleOrNull2 == null) {
            return;
        }
        textView.setText(label + " " + str + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
    }

    public static final void jAM6dcNA(Function1 function1, View view) {
        function1.invoke(view);
    }

    public static final void mTWLV(WalletBaseActivity walletBaseActivity, String event, String str, ArrayList labels, String str2, String str3, String screenName, Map map) {
        Intrinsics.checkNotNullParameter(walletBaseActivity, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str3, str2);
        arrayListArrayListOf.addAll(labels);
        Unit unit = Unit.INSTANCE;
        MkXy0K3.ivfTYNl(walletBaseActivity, "add_money", str, screenName, arrayListArrayListOf, event, map);
    }

    public static final void oZ7qYn(Fragment fragment, String event, String str, ArrayList labels, String str2, String str3, String screenName, String category, Map map) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(category, "category");
        Context contextRequireContext = fragment.requireContext();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str3, str2);
        arrayListArrayListOf.addAll(labels);
        Unit unit = Unit.INSTANCE;
        MkXy0K3.ivfTYNl(contextRequireContext, category, str, screenName, arrayListArrayListOf, event, map);
    }

    public static final void osx7Pl0E(TextView textView, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (z10) {
            textView.setTypeface(textView.getTypeface(), 1);
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static final void q1ORKN(OkJT6HP okJT6HP, String event, String str, ArrayList labels, String str2, String str3, String screenName, Map map) {
        Intrinsics.checkNotNullParameter(okJT6HP, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Context contextRequireContext = okJT6HP.requireContext();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str3, str2);
        arrayListArrayListOf.addAll(labels);
        Unit unit = Unit.INSTANCE;
        MkXy0K3.ivfTYNl(contextRequireContext, "add_money", str, screenName, arrayListArrayListOf, event, map);
    }

    public static /* synthetic */ void qLLw0g(Fragment fragment, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        zPJpxWz(fragment, str, str6, arrayList, str3, str4, str5, (i10 & 64) != 0 ? null : map);
    }

    public static /* synthetic */ void rJCQt16(WalletBaseActivity walletBaseActivity, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        mTWLV(walletBaseActivity, str, str6, arrayList, str3, str4, str5, (i10 & 64) != 0 ? null : map);
    }

    public static /* synthetic */ void rjljd6i(Fragment fragment, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        oZ7qYn(fragment, str, str7, arrayList, str3, str4, str5, str6, (i10 & 128) != 0 ? null : map);
    }

    public static final void rtsRj(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public static /* synthetic */ void uTIfLNK0(OkJT6HP okJT6HP, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        q1ORKN(okJT6HP, str, str6, arrayList, str3, str4, str5, (i10 & 64) != 0 ? null : map);
    }

    public static final void uYRSwDm(W8ZYB w8zyb, String event, String str, ArrayList labels, String str2, String str3, String screenName, Map map) {
        Intrinsics.checkNotNullParameter(w8zyb, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Context contextRequireContext = w8zyb.requireContext();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str3, str2);
        arrayListArrayListOf.addAll(labels);
        Unit unit = Unit.INSTANCE;
        MkXy0K3.ivfTYNl(contextRequireContext, "add_money", str, screenName, arrayListArrayListOf, event, map);
    }

    public static /* synthetic */ void yxejkub(W8ZYB w8zyb, String str, String str2, ArrayList arrayList, String str3, String str4, String str5, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        uYRSwDm(w8zyb, str, str6, arrayList, str3, str4, str5, (i10 & 64) != 0 ? null : map);
    }

    public static final void zDWsfFRp(TextView textView, String str, View dependentView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(dependentView, "dependentView");
        if (str != null && !StringsKt.isBlank(str)) {
            eLbhX59K(textView, eszJ2B0a(str));
        } else {
            textView.setVisibility(8);
            dependentView.setVisibility(8);
        }
    }

    public static final void zPJpxWz(Fragment fragment, String event, String str, ArrayList labels, String str2, String str3, String screenName, Map map) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Context contextRequireContext = fragment.requireContext();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str3, str2);
        arrayListArrayListOf.addAll(labels);
        Unit unit = Unit.INSTANCE;
        MkXy0K3.ivfTYNl(contextRequireContext, "add_money", str, screenName, arrayListArrayListOf, event, map);
    }
}
