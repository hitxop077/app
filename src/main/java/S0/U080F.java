package S0;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.EditTextPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceScreen;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F extends PreferenceFragment implements SharedPreferences.OnSharedPreferenceChangeListener {
    public CheckBoxPreference[] njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Preference.OnPreferenceChangeListener {
        public final boolean eszJ2B0a(Object obj) {
            if (obj == null) {
                return true;
            }
            String string = obj.toString();
            if (string.isEmpty()) {
                return true;
            }
            try {
                return new URI(string.replaceAll("%[st]", "").replaceAll("%f(?![0-9a-f])", "")).getScheme() != null;
            } catch (URISyntaxException unused) {
            }
        }

        @Override // android.preference.Preference.OnPreferenceChangeListener
        public boolean onPreferenceChange(Preference preference, Object obj) {
            if (eszJ2B0a(obj)) {
                return true;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(U080F.this.getActivity());
            builder.setTitle(XR9Xco.msg_error);
            builder.setMessage(XR9Xco.msg_invalid_value);
            builder.setCancelable(true);
            builder.show();
            return false;
        }

        public MY3jR() {
        }
    }

    public static CheckBoxPreference[] aXYSYCVY(PreferenceScreen preferenceScreen, String... strArr) {
        CheckBoxPreference[] checkBoxPreferenceArr = new CheckBoxPreference[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            checkBoxPreferenceArr[i10] = (CheckBoxPreference) preferenceScreen.findPreference(strArr[i10]);
        }
        return checkBoxPreferenceArr;
    }

    public final void eszJ2B0a() {
        ArrayList arrayList = new ArrayList(this.njNibPNp.length);
        for (CheckBoxPreference checkBoxPreference : this.njNibPNp) {
            if (checkBoxPreference.isChecked()) {
                arrayList.add(checkBoxPreference);
            }
        }
        boolean z10 = arrayList.size() <= 1;
        for (CheckBoxPreference checkBoxPreference2 : this.njNibPNp) {
            checkBoxPreference2.setEnabled((z10 && arrayList.contains(checkBoxPreference2)) ? false : true);
        }
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(H8UuVVi.preferences);
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        preferenceScreen.getSharedPreferences().registerOnSharedPreferenceChangeListener(this);
        this.njNibPNp = aXYSYCVY(preferenceScreen, "preferences_decode_1D_product", "preferences_decode_1D_industrial", "preferences_decode_QR", "preferences_decode_Data_Matrix", "preferences_decode_Aztec", "preferences_decode_PDF417");
        eszJ2B0a();
        ((EditTextPreference) preferenceScreen.findPreference("preferences_custom_product_search")).setOnPreferenceChangeListener(new MY3jR());
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        eszJ2B0a();
    }
}
