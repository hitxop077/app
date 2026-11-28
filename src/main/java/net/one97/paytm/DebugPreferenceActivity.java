package net.one97.paytm;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.SwitchPreference;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.utils.NetworkModule;
import java.util.Objects;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.Utils.PgChangeUrlActivity;
import net.one97.paytm.smssdk.SmsTestActivity;
import net.one97.paytm.taskPilotTest.TaskPilotTestActivity;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.utils.SFCacheUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DebugPreferenceActivity extends PaytmActivity {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends PreferenceFragment {
        public kotlinx.coroutines.IDClkQ0 njNibPNp = null;

        /* JADX INFO: renamed from: net.one97.paytm.DebugPreferenceActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C1577MY3jR extends androidx.fragment.app.VVpVRy {
            public boolean njNibPNp;

            public C1577MY3jR(boolean z10) {
                this.njNibPNp = z10;
            }

            public final /* synthetic */ void lF33E(View view, DialogInterface dialogInterface, int i10) {
                if (!this.njNibPNp) {
                    String string = ((EditText) view.findViewById(R.id.keyEditText)).getText().toString();
                    boolean zIsChecked = ((CheckBox) view.findViewById(R.id.fireEventFlux)).isChecked();
                    if (TextUtils.isEmpty(string)) {
                        Toast.makeText(getActivity(), "Please enter key to delete", 0).show();
                        return;
                    }
                    if (zIsChecked) {
                        SFCacheUtils.INSTANCE.removeVerticalData(string, true);
                    } else {
                        SFCacheUtils.INSTANCE.removeVerticalData(string);
                    }
                    Toast.makeText(getActivity(), "Value submitted in SFCache to be removed ", 0).show();
                    dialogInterface.dismiss();
                    return;
                }
                String string2 = ((EditText) view.findViewById(R.id.keyEditText)).getText().toString();
                String string3 = ((EditText) view.findViewById(R.id.valueEditText)).getText().toString();
                boolean zIsChecked2 = ((CheckBox) view.findViewById(R.id.fireEventFlux)).isChecked();
                boolean zIsChecked3 = ((CheckBox) view.findViewById(R.id.persistentCheckBox)).isChecked();
                if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                    Toast.makeText(getContext(), "Please enter key and value", 0).show();
                    return;
                }
                if (zIsChecked2) {
                    SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(string2, mEx3H(string3), zIsChecked3), true);
                } else {
                    SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(string2, mEx3H(string3), zIsChecked3));
                }
                Toast.makeText(getContext(), "Value submitted in SFCache", 0).show();
                dialogInterface.dismiss();
            }

            public final SFCacheDataType mEx3H(String str) {
                try {
                    try {
                        return new SFCacheDataType.IntTypeSF(Integer.parseInt(str));
                    } catch (NumberFormatException unused) {
                        return new SFCacheDataType.FloatTypeSF(Float.parseFloat(str));
                    }
                } catch (NumberFormatException unused2) {
                    if (str.equalsIgnoreCase("true")) {
                        return new SFCacheDataType.BooleanTypeSF(true);
                    }
                    return str.equalsIgnoreCase(SDKConstants.FALSE) ? new SFCacheDataType.BooleanTypeSF(false) : new SFCacheDataType.StringTypeSF(str);
                }
            }

            @Override // androidx.fragment.app.VVpVRy
            public Dialog onCreateDialog(Bundle bundle) {
                FragmentActivity activity = getActivity();
                if (activity == null) {
                    return super.onCreateDialog(bundle);
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                final View viewInflate = activity.getLayoutInflater().inflate(R.layout.dialog_input, (ViewGroup) null);
                if (!this.njNibPNp) {
                    ((EditText) viewInflate.findViewById(R.id.valueEditText)).setVisibility(8);
                    ((CheckBox) viewInflate.findViewById(R.id.persistentCheckBox)).setVisibility(8);
                }
                builder.setView(viewInflate).setPositiveButton("Submit", new DialogInterface.OnClickListener() { // from class: net.one97.paytm.C7hy1o
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        this.njNibPNp.lF33E(viewInflate, dialogInterface, i10);
                    }
                }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: net.one97.paytm.MNBnd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        dialogInterface.dismiss();
                    }
                });
                return builder.create();
            }
        }

        public static /* synthetic */ boolean c1pvtY(Preference preference, Object obj) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            NetworkModule.setIsResponseIntercepted(bool, NetworkModule.getAutomationId());
            p480pl.MY3jR.rtsRj(bool);
            return true;
        }

        public static /* synthetic */ boolean eImdmIyv(Preference preference, Object obj) {
            net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).eImdmIyv("hawkeye_filter_enabled_for_launch", ((Boolean) obj).booleanValue(), false);
            return true;
        }

        public static /* synthetic */ void sMxPLer(EditText editText, Preference preference, Dialog dialog, View view) {
            String string = editText.getText().toString();
            NetworkModule.setIsResponseIntercepted(NetworkModule.isResponseIntercepted(), string);
            p480pl.MY3jR.jAM6dcNA(string);
            preference.setTitle("Change Automation Id - " + p480pl.MY3jR.aXYSYCVY());
            dialog.dismiss();
        }

        public final /* synthetic */ boolean aNB31q(Preference preference) {
            Toast.makeText(getContext(), "Please wait...", 0).show();
            p585t5.RFQ3AA8.bsO5Vo(getContext(), CJRCommonNetworkCall.VerticalId.PAYMENTSBANK, new t5.RFQ3AA8.MY3jR() { // from class: net.one97.paytm.IvVqPzQ
                @Override // t5.RFQ3AA8.MY3jR
                public final void eszJ2B0a(IntegrityResultPayload integrityResultPayload) {
                    this.eszJ2B0a.ydGaB1bU(integrityResultPayload);
                }
            }, false, 10000L, 2);
            return true;
        }

        public final /* synthetic */ void akPTh9t(EditText editText, EditText editText2, EditText editText3, Dialog dialog, View view) {
            oqgjooY(editText.getText(), editText2.getText(), editText3.getText());
            dialog.dismiss();
        }

        public final void baBvqf(String str) {
            if (getActivity() == null) {
                return;
            }
            final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(getActivity());
            jmXmcSi.setTitle("Verdict");
            jmXmcSi.zDWsfFRp(str);
            jmXmcSi.setCancelable(true);
            jmXmcSi.setCanceledOnTouchOutside(true);
            jmXmcSi.eLbhX59K(-1, "OK", new View.OnClickListener() { // from class: net.one97.paytm.IDClkQ0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jmXmcSi.dismiss();
                }
            });
            jmXmcSi.show();
        }

        public final /* synthetic */ boolean bzHsCEa(Preference preference) {
            startActivity(new Intent(getActivity(), (Class<?>) PgChangeUrlActivity.class));
            return true;
        }

        public final /* synthetic */ boolean ceTXybVl(Preference preference) {
            startActivity(new Intent(getContext(), (Class<?>) TaskPilotTestActivity.class));
            return true;
        }

        public final /* synthetic */ boolean d3penA(Preference preference) {
            startActivity(new Intent(getContext(), (Class<?>) SmsTestActivity.class));
            return true;
        }

        public final void dhljW(final Dialog dialog) {
            final EditText editText = (EditText) dialog.findViewById(R.id.prod_sso);
            final EditText editText2 = (EditText) dialog.findViewById(R.id.prod_user_id);
            final EditText editText3 = (EditText) dialog.findViewById(R.id.prod_authorization);
            Button button = (Button) dialog.findViewById(R.id.f3872ok);
            Button button2 = (Button) dialog.findViewById(R.id.cancel);
            editText.setText(jdF33N("prod_sso_debug"));
            editText2.setText(jdF33N("prod_user_id_debug"));
            editText3.setText(jdF33N("prod_authorization_debug"));
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.ANa7XE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.akPTh9t(editText, editText2, editText3, dialog, view);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.CpUzy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dialog.dismiss();
                }
            });
        }

        public final /* synthetic */ boolean egsKh(Preference preference) {
            startActivity(new Intent(getContext(), (Class<?>) PermissionRequestDeeplinkTestActivity.class));
            return true;
        }

        public final /* synthetic */ boolean f4bPf(Preference preference) {
            startActivity(new Intent(getContext(), (Class<?>) PDDebugV2Activity.class));
            return true;
        }

        public final /* synthetic */ boolean fIz14cTt(Preference preference) {
            Dialog dialog = new Dialog(getActivity());
            dialog.setContentView(R.layout.prod_auth_config);
            dialog.setTitle("Add Rule");
            dhljW(dialog);
            dialog.show();
            return true;
        }

        public final /* synthetic */ boolean fk0tr(Preference preference) {
            startActivity(new Intent(getActivity(), (Class<?>) SfHomeDebugActivity.class));
            return true;
        }

        public final /* synthetic */ boolean gA0EO(Preference preference) {
            startActivity(new Intent(getActivity(), (Class<?>) MockUrlActivity.class));
            return true;
        }

        public final /* synthetic */ boolean gOqrBax(Preference preference) {
            startActivity(new Intent(getActivity(), (Class<?>) PhoenixDebugActivity.class));
            return true;
        }

        public final /* synthetic */ boolean hOK23P5(Preference preference) {
            startActivity(new Intent(getActivity(), (Class<?>) MockHeaderActivity.class));
            return true;
        }

        public final void htsFy(String str, String str2) {
            net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).wtGiK9b(str2, str, false);
        }

        public final /* synthetic */ void jNLC3lHE(Preference preference, String str) {
            if (getContext() != null) {
                if (str.equalsIgnoreCase("UPLOAD_SUCCESS")) {
                    Toast.makeText(getContext(), "HawkEye Upload Successful", 0).show();
                } else {
                    Toast.makeText(getContext(), "HawkEye Upload Failed", 0).show();
                }
            }
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.njNibPNp;
            if (iDClkQ0 != null && iDClkQ0.isActive()) {
                this.njNibPNp.dUI84(null);
            }
            if (preference.isEnabled()) {
                return;
            }
            preference.setEnabled(true);
        }

        public final String jdF33N(String str) {
            return net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).bsO5Vo(str, "", false);
        }

        public final /* synthetic */ boolean kOOHmYh(final Preference preference, Preference preference2) {
            preference.setEnabled(false);
            this.njNibPNp = net.one97.paytm.utils.errorAnalytics.AAnYcst.eszJ2B0a.aXYSYCVY(new net.one97.paytm.utils.errorAnalytics.RFQ3AA8() { // from class: net.one97.paytm.LzHtV
                @Override // net.one97.paytm.utils.errorAnalytics.RFQ3AA8
                public final void eszJ2B0a(String str) {
                    this.eszJ2B0a.jNLC3lHE(preference, str);
                }
            });
            net.one97.paytm.utils.PI2oT3rO.eLbhX59K();
            return true;
        }

        public final /* synthetic */ boolean m7KrVcu(Preference preference, Preference preference2) {
            Dialog dialog = new Dialog(getActivity());
            dialog.setContentView(R.layout.prod_automation_id_dialog);
            dialog.setTitle("Change Automation ID");
            pXVfQS(dialog, preference);
            dialog.show();
            return true;
        }

        public final /* synthetic */ void myMyVU(IntegrityResultPayload integrityResultPayload) {
            integrityResultPayload.setIntegrityToken("");
            baBvqf(integrityResultPayload.toString());
            if (integrityResultPayload.getIntegrityPayloadOnline() == null) {
                Objects.toString(integrityResultPayload.getIntegrityPayloadOffline().getDeviceRecognitionVerdict());
                integrityResultPayload.getStaleTime();
            } else {
                Objects.toString(integrityResultPayload.getIntegrityPayloadOnline().getDeviceRecognitionVerdict());
                Objects.toString(integrityResultPayload.getIntegrityPayloadOffline().getDeviceRecognitionVerdict());
                integrityResultPayload.getStaleTime();
            }
        }

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R.xml.debug_preference);
            Toast.makeText(getContext(), GTMLoader.pGHyP().kHUok5hr("sampleKeyRealtime", "Default"), 1).show();
            findPreference("h5_url").setSummary(p594te.MY3jR.zDWsfFRp());
            Preference preferenceFindPreference = findPreference("MockUrlActivity");
            if (preferenceFindPreference != null) {
                preferenceFindPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.D4KLUvX
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.gA0EO(preference);
                    }
                });
            }
            Preference preferenceFindPreference2 = findPreference("SfHomeDebugMainActivity");
            if (preferenceFindPreference2 != null) {
                preferenceFindPreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.FtRxP0tp
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.fk0tr(preference);
                    }
                });
            }
            Preference preferenceFindPreference3 = findPreference("ClearNetworkCache");
            if (preferenceFindPreference3 != null) {
                preferenceFindPreference3.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.VaiTyLF
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.sVizei(preference);
                    }
                });
            }
            Preference preferenceFindPreference4 = findPreference("MockHeaderActivity");
            if (preferenceFindPreference4 != null) {
                preferenceFindPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.ROakya
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.hOK23P5(preference);
                    }
                });
            }
            Preference preferenceFindPreference5 = findPreference("DynamicAppsFlyerLinkGenerate");
            if (preferenceFindPreference5 != null) {
                preferenceFindPreference5.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.CPitRVD
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.yiLiUsMh(preference);
                    }
                });
            }
            Preference preferenceFindPreference6 = findPreference("MiniAppSettings");
            if (preferenceFindPreference6 != null) {
                preferenceFindPreference6.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.BcXKTU
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.gOqrBax(preference);
                    }
                });
            }
            Preference preferenceFindPreference7 = findPreference("PGBaseUrl");
            if (preferenceFindPreference7 != null) {
                preferenceFindPreference7.setSummary("Current Url:" + NativeSdkGtmLoader.getBaseUrl());
                preferenceFindPreference7.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.AjKBk
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.bzHsCEa(preference);
                    }
                });
            }
            final Preference preferenceFindPreference8 = findPreference("LaunchHawkEyeUploads");
            if (preferenceFindPreference8 != null) {
                preferenceFindPreference8.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.Wg91SLQ
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.kOOHmYh(preferenceFindPreference8, preference);
                    }
                });
            }
            findPreference("buildCLISDKStatus").setTitle("CLISDKStatus:" + net.one97.paytm.utils.N1vNRFSd.eszJ2B0a(getContext()));
            findPreference("BuildTypeSelected").setTitle("QaBuildType:" + p480pl.MY3jR.dUI84());
            findPreference("ibVersionCode").setTitle("IB Version Code::100");
            ((SwitchPreference) findPreference("ScreenshotModeDisableDebug")).setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: net.one97.paytm.ZIAa4n
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return this.eszJ2B0a.wZvYQ(preference, obj);
                }
            });
            ((SwitchPreference) findPreference("PreponeDisable")).setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: net.one97.paytm.Ctz0A
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return this.eszJ2B0a.z3luKc(preference, obj);
                }
            });
            findPreference("PermissionRequestDeeplinkTest").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.FjjWA4N
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.egsKh(preference);
                }
            });
            findPreference("taskPilotTest").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.PI2oT3rO
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.ceTXybVl(preference);
                }
            });
            findPreference("smsTest").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.IGmZk
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.d3penA(preference);
                }
            });
            Preference preferenceFindPreference9 = findPreference("discoveryDebug");
            if (preferenceFindPreference9 != null) {
                preferenceFindPreference9.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.FtzTzIH2
                    @Override // android.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return this.eszJ2B0a.f4bPf(preference);
                    }
                });
            }
            findPreference("jarvisIntegrity").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.HUx1xD
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.sgXstV(preference);
                }
            });
            findPreference("bankIntegrity").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.HTDmd
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.aNB31q(preference);
                }
            });
            findPreference("prodAuthData").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.GJpNs6
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.fIz14cTt(preference);
                }
            });
            SwitchPreference switchPreference = (SwitchPreference) findPreference("networkInterception");
            switchPreference.setChecked(p480pl.MY3jR.yxejkub());
            switchPreference.setSelectable(true);
            switchPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: net.one97.paytm.EfnyevO
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return DebugPreferenceActivity.MY3jR.c1pvtY(preference, obj);
                }
            });
            final Preference preferenceFindPreference10 = findPreference("automationId");
            preferenceFindPreference10.setTitle("Change Automation Id - " + p480pl.MY3jR.aXYSYCVY());
            preferenceFindPreference10.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.FOuNY
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.m7KrVcu(preferenceFindPreference10, preference);
                }
            });
            findPreference("doAThreadDump").setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: net.one97.paytm.KpPYc30
                @Override // android.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return this.eszJ2B0a.rrOpSI(preference);
                }
            });
            ((SwitchPreference) findPreference("hawkeyeFilterEngine")).setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: net.one97.paytm.PNhZ1c
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public final boolean onPreferenceChange(Preference preference, Object obj) {
                    return DebugPreferenceActivity.MY3jR.eImdmIyv(preference, obj);
                }
            });
        }

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public void onDestroyView() {
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.njNibPNp;
            if (iDClkQ0 != null && iDClkQ0.isActive()) {
                this.njNibPNp.dUI84(null);
            }
            super.onDestroyView();
        }

        public final void oqgjooY(Editable editable, Editable editable2, Editable editable3) {
            htsFy(editable != null ? editable.toString() : "", "prod_sso_debug");
            htsFy(editable2 != null ? editable2.toString() : "", "prod_user_id_debug");
            htsFy(editable3 != null ? editable3.toString() : "", "prod_authorization_debug");
        }

        public final void pXVfQS(final Dialog dialog, final Preference preference) {
            final EditText editText = (EditText) dialog.findViewById(R.id.et_automation_id);
            Button button = (Button) dialog.findViewById(R.id.f3872ok);
            Button button2 = (Button) dialog.findViewById(R.id.cancel);
            editText.setText(p480pl.MY3jR.aXYSYCVY());
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.MCUSO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DebugPreferenceActivity.MY3jR.sMxPLer(editText, preference, dialog, view);
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.HUwff
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dialog.dismiss();
                }
            });
        }

        public final /* synthetic */ boolean rrOpSI(Preference preference) {
            new net.one97.paytm.chat.VVpVRy(getContext()).eLbhX59K(getActivity());
            return true;
        }

        public final /* synthetic */ boolean sVizei(Preference preference) {
            CJRVolley.getRequestQueue(CJRJarvisApplication.getAppContext()).getCache().clear();
            Toast.makeText(getActivity(), "Network Cache is Cleared", 0).show();
            return true;
        }

        public final /* synthetic */ boolean sgXstV(Preference preference) {
            Toast.makeText(getContext(), "Please wait...", 0).show();
            p585t5.RFQ3AA8.n84TFkA9(getContext(), CJRCommonNetworkCall.VerticalId.JARVIS, new t5.RFQ3AA8.MY3jR() { // from class: net.one97.paytm.OhhnIqrf
                @Override // t5.RFQ3AA8.MY3jR
                public final void eszJ2B0a(IntegrityResultPayload integrityResultPayload) {
                    this.eszJ2B0a.myMyVU(integrityResultPayload);
                }
            }, true, 10000L);
            return true;
        }

        public final /* synthetic */ boolean wZvYQ(Preference preference, Object obj) {
            C6.AAnYcst.yxejkub(getActivity().getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).eImdmIyv(p497q7.SFMiYa.FLAG_SCREEN_MODE_ENABLE, ((Boolean) obj).booleanValue(), true);
            return true;
        }

        public final /* synthetic */ void ydGaB1bU(IntegrityResultPayload integrityResultPayload) {
            integrityResultPayload.setIntegrityToken("");
            baBvqf(integrityResultPayload.toString());
            if (integrityResultPayload.getIntegrityPayloadOnline() == null) {
                Objects.toString(integrityResultPayload.getIntegrityPayloadOffline().getDeviceRecognitionVerdict());
                integrityResultPayload.getStaleTime();
            } else {
                Objects.toString(integrityResultPayload.getIntegrityPayloadOnline().getDeviceRecognitionVerdict());
                Objects.toString(integrityResultPayload.getIntegrityPayloadOffline().getDeviceRecognitionVerdict());
                integrityResultPayload.getStaleTime();
            }
        }

        public final /* synthetic */ boolean yiLiUsMh(Preference preference) {
            startActivity(new Intent(getActivity(), (Class<?>) MockAppsFlyerActivity.class));
            return true;
        }

        public final /* synthetic */ boolean z3luKc(Preference preference, Object obj) {
            net.one97.paytm.perf.macro.AAnYcst.eszJ2B0a.aXYSYCVY(getActivity().getApplicationContext(), !((Boolean) obj).booleanValue());
            return true;
        }
    }

    public static /* synthetic */ androidx.core.view.HTDmd z4RQA(View view, androidx.core.view.HTDmd hTDmd) {
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = n1vNRFSdOsx7Pl0E.eszJ2B0a;
        marginLayoutParams.topMargin = n1vNRFSdOsx7Pl0E.aXYSYCVY;
        marginLayoutParams.rightMargin = n1vNRFSdOsx7Pl0E.eLbhX59K;
        marginLayoutParams.bottomMargin = n1vNRFSdOsx7Pl0E.zDWsfFRp;
        view.setLayoutParams(marginLayoutParams);
        return androidx.core.view.HTDmd.aXYSYCVY;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public net.one97.paytm.utils.XaeRKn getSystemBarInsetMode() {
        return net.one97.paytm.utils.XaeRKn.BOTH;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.core.view.B7egvu.oG3PNj(findViewById(android.R.id.content), new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.IJQvNt
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return DebugPreferenceActivity.z4RQA(view, hTDmd);
            }
        });
        getFragmentManager().beginTransaction().replace(android.R.id.content, new MY3jR()).commit();
    }
}
