package net.one97.paytm.upiplugin;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.N1vNRFSd;
import androidx.databinding.VI3TfJlk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.upiplugin.databinding.DialogDuringCallPaymentWarningBindingImpl;
import net.one97.paytm.upiplugin.databinding.FragmentUpiPluginAutolinkingConsentBindingImpl;
import p363lp.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_DIALOGDURINGCALLPAYMENTWARNING = 1;
    private static final int LAYOUT_FRAGMENTUPIPLUGINAUTOLINKINGCONSENT = 2;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(2);
            eszJ2B0a = map;
            map.put("layout/dialog_during_call_payment_warning_0", Integer.valueOf(XbU7b.dialog_during_call_payment_warning));
            map.put("layout/fragment_upi_plugin_autolinking_consent_0", Integer.valueOf(XbU7b.fragment_upi_plugin_autolinking_consent));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(1);
            eszJ2B0a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(2);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(XbU7b.dialog_during_call_payment_warning, 1);
        sparseIntArray.put(XbU7b.fragment_upi_plugin_autolinking_consent, 2);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return (String) MY3jR.eszJ2B0a.get(i10);
    }

    @Override // androidx.databinding.N1vNRFSd
    public VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View view, int i10) {
        int i11 = INTERNAL_LAYOUT_ID_LOOKUP.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i11 == 1) {
            if ("layout/dialog_during_call_payment_warning_0".equals(tag)) {
                return new DialogDuringCallPaymentWarningBindingImpl(xbU7b, view);
            }
            throw new IllegalArgumentException("The tag for dialog_during_call_payment_warning is invalid. Received: " + tag);
        }
        if (i11 != 2) {
            return null;
        }
        if ("layout/fragment_upi_plugin_autolinking_consent_0".equals(tag)) {
            return new FragmentUpiPluginAutolinkingConsentBindingImpl(xbU7b, view);
        }
        throw new IllegalArgumentException("The tag for fragment_upi_plugin_autolinking_consent is invalid. Received: " + tag);
    }

    @Override // androidx.databinding.N1vNRFSd
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = (Integer) AAnYcst.eszJ2B0a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.N1vNRFSd
    public VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
