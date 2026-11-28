package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy<S> extends Gyx10a {
    public DateSelector gmzPK;
    public int vo5p9AUA;
    public CalendarConstraints zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends VI3TfJlk {
        public MY3jR() {
        }

        @Override // com.google.android.material.datepicker.VI3TfJlk
        public void aXYSYCVY(Object obj) {
            Iterator it2 = VVpVRy.this.njNibPNp.iterator();
            while (it2.hasNext()) {
                ((VI3TfJlk) it2.next()).aXYSYCVY(obj);
            }
        }

        @Override // com.google.android.material.datepicker.VI3TfJlk
        public void eszJ2B0a() {
            Iterator it2 = VVpVRy.this.njNibPNp.iterator();
            while (it2.hasNext()) {
                ((VI3TfJlk) it2.next()).eszJ2B0a();
            }
        }
    }

    public static VVpVRy fNlKEW8(DateSelector dateSelector, int i10, CalendarConstraints calendarConstraints) {
        VVpVRy vVpVRy = new VVpVRy();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        vVpVRy.setArguments(bundle);
        return vVpVRy;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.vo5p9AUA = bundle.getInt("THEME_RES_ID_KEY");
        this.gmzPK = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.zYD7SXW6 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.gmzPK.jQ1un5PA(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.vo5p9AUA)), viewGroup, bundle, this.zYD7SXW6, new MY3jR());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.vo5p9AUA);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.gmzPK);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.zYD7SXW6);
    }
}
