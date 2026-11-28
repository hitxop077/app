package K9;

import android.R;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends p562sd.GU39Hcg implements DatePickerDialog.OnDateSetListener {
    public String njNibPNp;
    public InterfaceC0105MY3jR vo5p9AUA;

    /* JADX INFO: renamed from: K9.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0105MY3jR {
        void eszJ2B0a(String str);
    }

    public MY3jR(String str, InterfaceC0105MY3jR interfaceC0105MY3jR) {
        this.njNibPNp = str;
        this.vo5p9AUA = interfaceC0105MY3jR;
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), R.style.Theme.Holo.Light.Dialog.NoActionBar, this, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.getDatePicker().setMaxDate(calendar.getTimeInMillis());
        datePickerDialog.updateDate(1990, 0, 1);
        if (!TextUtils.isEmpty(this.njNibPNp)) {
            String[] strArrSplit = this.njNibPNp.split("/");
            datePickerDialog.updateDate(Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[1]) - 1, Integer.parseInt(strArrSplit[0]));
        }
        return datePickerDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        this.vo5p9AUA.eszJ2B0a(i12 + "/" + (i11 + 1) + "/" + i10);
    }
}
