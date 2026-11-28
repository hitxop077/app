package net.one97.paytm;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SfHomeDebugActivity extends PaytmActivity {
    public SwitchCompat gmzPK;
    public C6.AAnYcst njNibPNp = C6.AAnYcst.mTWLV(CJRJarvisApplication.getAppContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH);
    public SwitchCompat vo5p9AUA;
    public CompoundButton.OnCheckedChangeListener xINpNt2d;
    public CompoundButton.OnCheckedChangeListener zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends androidx.fragment.app.VVpVRy {
        public String njNibPNp;

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void mEx3H(View view, DialogInterface dialogInterface, int i10) {
            String string = ((EditText) view.findViewById(R.id.valueText)).getText().toString();
            try {
                Long.parseLong(string);
                Toast.makeText(getActivity(), "Value saved: " + string, 0).show();
                net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).wtGiK9b(this.njNibPNp, string, false);
            } catch (NumberFormatException unused) {
                Toast.makeText(getActivity(), "Invalid long value: " + string, 0).show();
            }
        }

        @Override // androidx.fragment.app.VVpVRy
        public Dialog onCreateDialog(Bundle bundle) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return super.onCreateDialog(bundle);
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            final View viewInflate = activity.getLayoutInflater().inflate(R.layout.dialog_input_shared_pref, (ViewGroup) null);
            builder.setView(viewInflate).setPositiveButton("Submit", new DialogInterface.OnClickListener() { // from class: net.one97.paytm.J91M57db
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.mEx3H(viewInflate, dialogInterface, i10);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: net.one97.paytm.OkJT6HP
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return builder.create();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends androidx.fragment.app.VVpVRy {
        public final /* synthetic */ void mEx3H(EditText editText, DialogInterface dialogInterface, int i10) {
            String strTrim = editText.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim) && (getActivity() instanceof SfHomeDebugActivity)) {
                ((SfHomeDebugActivity) getActivity()).iKLSkMU1(strTrim);
            }
        }

        @Override // androidx.fragment.app.VVpVRy
        public Dialog onCreateDialog(Bundle bundle) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return super.onCreateDialog(bundle);
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            View viewInflate = activity.getLayoutInflater().inflate(R.layout.dialog_input_shared_pref, (ViewGroup) null);
            final EditText editText = (EditText) viewInflate.findViewById(R.id.valueText);
            editText.setHint("Enter Home Page URL");
            editText.setText(net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).bsO5Vo("mockHomePageUrl", "", false));
            builder.setTitle("Mock HomePage Url").setView(viewInflate).setPositiveButton("Submit", new DialogInterface.OnClickListener() { // from class: net.one97.paytm.OQ2mkx
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    this.njNibPNp.mEx3H(editText, dialogInterface, i10);
                }
            }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: net.one97.paytm.N5eB4Pb
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return builder.create();
        }
    }

    public static /* synthetic */ Unit nimiGA(List list) {
        return null;
    }

    public static /* synthetic */ androidx.core.view.HTDmd xDFeab8G(View view, androidx.core.view.HTDmd hTDmd) {
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.oZ7qYn());
        view.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E.zDWsfFRp);
        return hTDmd;
    }

    public final /* synthetic */ void b1ifR025(CompoundButton compoundButton, boolean z10) {
        sKXAQ1t(String.valueOf(z10), "collect_request_v1");
    }

    public final /* synthetic */ void d2pAT() {
        Toast.makeText(this, "JSON must contain 'items' array. Please check the structure.", 1).show();
    }

    public final void dJso1(String str) {
        Exception e10;
        Item item;
        try {
            str.substring(0, Math.min(100, str.length()));
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("items")) {
                runOnUiThread(new Runnable() { // from class: net.one97.paytm.GOAYge
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.d2pAT();
                    }
                });
                return;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            final ArrayList arrayList = new ArrayList();
            jSONArray.length();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                Objects.toString(jSONObject2);
                Item item2 = new Item();
                if (jSONObject2 != null) {
                    try {
                        item = (Item) SFGsonUtils.INSTANCE.getPojoFromJsonWithoutCoroutine(jSONObject2.toString(), Item.class, false);
                        try {
                            Objects.toString(item.getCustomProperties());
                            item.getmExpiryDate();
                        } catch (Exception e11) {
                            e10 = e11;
                            e10.getMessage();
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        item = item2;
                    }
                    item2 = item;
                }
                SFCacheItem sFCacheItem = new SFCacheItem(item2, null, 1);
                sFCacheItem.setUniqueId(item2.getUniqueId());
                arrayList.add(sFCacheItem);
            }
            arrayList.size();
            kotlinx.coroutines.HicDZW.ivfTYNl(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new Function2() { // from class: net.one97.paytm.Y1YjOjK6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return this.njNibPNp.jMJwZ(arrayList, (kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2);
                }
            });
        } catch (JSONException e13) {
            e13.getMessage();
            runOnUiThread(new Runnable() { // from class: net.one97.paytm.EqoNERY
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.uvpAZ(e13);
                }
            });
        } catch (Exception e14) {
            e14.getMessage();
            runOnUiThread(new Runnable() { // from class: net.one97.paytm.Ln4GY
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.v8p4FNN(e14);
                }
            });
        }
    }

    public final boolean dUMDR3(String str, String str2) {
        try {
            JSONArray jSONArrayI2VlO = MockUrlActivity.i2VlO(CJRJarvisApplication.getAppContext());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rule_type", "GTM Override");
            jSONObject.put(CJRConstants.SEARCH_PATTERN_TAG, SFConstants.KEY_NEW_HOME_URL);
            jSONObject.put(CJRConstants.REPLACEMENT_PATTERN_TAG, str);
            jSONObject.put("is_muted", false);
            jSONArrayI2VlO.put(jSONObject);
            MockUrlActivity.nhkrxQ(CJRJarvisApplication.getAppContext(), jSONArrayI2VlO);
            return true;
        } catch (JSONException e10) {
            e10.getMessage();
            return false;
        }
    }

    public final /* synthetic */ void e6J7pX(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv("disable_paytm_true_time", z10, false);
    }

    public final /* synthetic */ void fUgw8K(CompoundButton compoundButton, boolean z10) {
        net.one97.paytm.utils.Qq2TyU2J.eszJ2B0a.qLLw0g(z10, this);
    }

    public final /* synthetic */ void fuOP47Cb(View view) {
        new RFQ3AA8().show(getSupportFragmentManager(), "MockHomePageUrlDialogFragment");
    }

    public final void gYrer6() {
        final Dialog dialog = new Dialog(this, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
        dialog.setContentView(R.layout.dialog_reminder_data);
        final EditText editText = (EditText) dialog.findViewById(R.id.reminderDataEditText);
        if (editText != null) {
            editText.setFilters(new InputFilter[0]);
            editText.setInputType(131073);
            editText.setScrollBarStyle(0);
        }
        Button button = (Button) dialog.findViewById(R.id.submitButton);
        Button button2 = (Button) dialog.findViewById(R.id.cancelButton);
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.RVhqXS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.xcLzV(editText, dialog, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Ic4QO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void iKLSkMU1(String str) {
        dUMDR3(str, "mockhomepageurl");
        this.njNibPNp.wtGiK9b("mockHomePageUrl", str, false);
        this.njNibPNp.eImdmIyv("homePageTestUrl", false, false);
        this.njNibPNp.eImdmIyv("homePageMockUrl", false, false);
        nQhc4EwB(this.vo5p9AUA, false, this.zYD7SXW6);
        nQhc4EwB(this.gmzPK, false, this.xINpNt2d);
    }

    public final /* synthetic */ void j22Ow9vN(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv("disable_recco_insertion_from_chat_send_bird", z10, false);
    }

    public final /* synthetic */ void jLPNJQ(View view) {
        new DebugPreferenceActivity.MY3jR.C1577MY3jR(true).show(getSupportFragmentManager(), "CacheEntryDialogFragment");
    }

    public final /* synthetic */ Object jMJwZ(List list, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
        try {
            SFCacheUtils.INSTANCE.update(SFCacheOperation.UPDATE, list, new Function1() { // from class: net.one97.paytm.PmBelf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SfHomeDebugActivity.nimiGA((List) obj);
                }
            }, continuation);
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            runOnUiThread(new Runnable() { // from class: net.one97.paytm.WNxFDvX
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.kZTVc(e10);
                }
            });
            return null;
        }
    }

    public final /* synthetic */ void kZTVc(Exception exc) {
        Toast.makeText(this, "Error updating cache: " + exc.getMessage(), 0).show();
    }

    public final /* synthetic */ void lMYBjm1Z(View view) {
        new AAnYcst("AUTO_DISMISS_TIMER").show(getSupportFragmentManager(), "CacheDeleteDialogFragment");
    }

    public final void nQhc4EwB(SwitchCompat switchCompat, boolean z10, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        if (switchCompat == null) {
            return;
        }
        switchCompat.setOnCheckedChangeListener(null);
        switchCompat.setChecked(z10);
        switchCompat.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.activity.NUIvmoc.eszJ2B0a(this);
        setContentView(R.layout.activity_sf_home_debug);
        androidx.core.view.B7egvu.oG3PNj(findViewById(android.R.id.content), new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.SSStvurU
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return SfHomeDebugActivity.xDFeab8G(view, hTDmd);
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Vq0zTrP6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.rVVCuD(view);
                }
            });
        }
        SwitchCompat switchCompat = (SwitchCompat) findViewById(R.id.DarkModeUIDebug);
        switchCompat.setChecked(CJRJarvisApplication.isPaytmDarkModeEnabled());
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.IY86dI
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.fUgw8K(compoundButton, z10);
            }
        });
        SwitchCompat switchCompat2 = (SwitchCompat) findViewById(R.id.IgnoreDarkBottomTab);
        switchCompat2.setChecked(this.njNibPNp.qLLw0g("ignoreDarkBottomTabMock", false, false));
        switchCompat2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.Sg6cNNJ
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.vuQglJb(compoundButton, z10);
            }
        });
        SwitchCompat switchCompat3 = (SwitchCompat) findViewById(R.id.IgnoreLightBottomTab);
        switchCompat3.setChecked(this.njNibPNp.qLLw0g("ignoreLightBottomTabMock", false, false));
        switchCompat3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.H2DWl
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.wF4dOnYr(compoundButton, z10);
            }
        });
        String[] stringArray = CJRJarvisApplication.getAppContext().getResources().getStringArray(R.array.dark_landing_mock_key);
        String[] stringArray2 = CJRJarvisApplication.getAppContext().getResources().getStringArray(R.array.dark_landing_mock_value);
        Spinner spinner = (Spinner) findViewById(R.id.mockDarkLandingScreenSpinner);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, stringArray);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        String strBsO5Vo = this.njNibPNp.bsO5Vo("MockDarkLandingScreen", "default", false);
        int i10 = 0;
        while (true) {
            if (i10 >= stringArray2.length) {
                i10 = 0;
                break;
            } else if (stringArray2[i10].equals(strBsO5Vo)) {
                break;
            } else {
                i10++;
            }
        }
        spinner.setSelection(i10);
        spinner.setOnItemSelectedListener(new MY3jR(stringArray2));
        SwitchCompat switchCompat4 = (SwitchCompat) findViewById(R.id.EnforceDeeplinkUrlAllowlist);
        switchCompat4.setChecked(this.njNibPNp.qLLw0g("enforceDeeplinkUrlAllowlist", true, false));
        switchCompat4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.JjvEnYw
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.v5dmPkk(compoundButton, z10);
            }
        });
        SwitchCompat switchCompat5 = (SwitchCompat) findViewById(R.id.IgnoreJsFileInOmSDK);
        switchCompat5.setChecked(this.njNibPNp.qLLw0g(SFConstants.IGNORE_JS_FILE_IN_OM_SDK, false, false));
        switchCompat5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.BB13E1gA
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.qOG2riO(compoundButton, z10);
            }
        });
        SwitchCompat switchCompat6 = (SwitchCompat) findViewById(R.id.collect_request_v1);
        switchCompat6.setChecked(Boolean.parseBoolean(rIHX3("collect_request_v1")));
        switchCompat6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.DVb0tc
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.b1ifR025(compoundButton, z10);
            }
        });
        ((AppCompatTextView) findViewById(R.id.addSFVerticalCache)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.ZCSXESq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.jLPNJQ(view);
            }
        });
        ((AppCompatTextView) findViewById(R.id.removeSFVerticalCache)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Kzoay5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.x1WJE9FH(view);
            }
        });
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.addReminderData);
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.JWMyM
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.pLwVUFgf(view);
                }
            });
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.updateIslandPopupDismissTime);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.MF0hzK
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.lMYBjm1Z(view);
                }
            });
        }
        this.vo5p9AUA = (SwitchCompat) findViewById(R.id.homePageTestUrl);
        this.gmzPK = (SwitchCompat) findViewById(R.id.homePageMockUrl);
        this.vo5p9AUA.setChecked(this.njNibPNp.qLLw0g("homePageTestUrl", false, false));
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.BfwhFBL
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.pJRO5(compoundButton, z10);
            }
        };
        this.zYD7SXW6 = onCheckedChangeListener;
        this.vo5p9AUA.setOnCheckedChangeListener(onCheckedChangeListener);
        this.gmzPK.setChecked(this.njNibPNp.qLLw0g("homePageMockUrl", false, false));
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.TL9Sj
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.t6vEnjR(compoundButton, z10);
            }
        };
        this.xINpNt2d = onCheckedChangeListener2;
        this.gmzPK.setOnCheckedChangeListener(onCheckedChangeListener2);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) findViewById(R.id.mockHomePageUrl);
        if (appCompatTextView3 != null) {
            appCompatTextView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Qx6rZux1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.fuOP47Cb(view);
                }
            });
        }
        SwitchCompat switchCompat7 = (SwitchCompat) findViewById(R.id.disable_lighter_api_call_push);
        switchCompat7.setChecked(this.njNibPNp.qLLw0g("disable_lighter_api_call_push", false, false));
        switchCompat7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.C5n1dZn
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.rpQQ1bZ(compoundButton, z10);
            }
        });
        SwitchCompat switchCompat8 = (SwitchCompat) findViewById(R.id.disable_recco_insertion_from_chat_send_bird);
        switchCompat8.setChecked(this.njNibPNp.qLLw0g("disable_recco_insertion_from_chat_send_bird", false, false));
        switchCompat8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.RVm1H
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.j22Ow9vN(compoundButton, z10);
            }
        });
        SwitchCompat switchCompat9 = (SwitchCompat) findViewById(R.id.disable_paytm_true_time);
        switchCompat9.setChecked(this.njNibPNp.qLLw0g("disable_paytm_true_time", false, false));
        switchCompat9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.BUkEd
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.e6J7pX(compoundButton, z10);
            }
        });
    }

    public final /* synthetic */ void pJRO5(CompoundButton compoundButton, boolean z10) {
        if (z10) {
            nQhc4EwB(this.gmzPK, false, this.xINpNt2d);
            this.njNibPNp.eImdmIyv("homePageMockUrl", false, false);
        }
        if (!dUMDR3(z10 ? "https://storefront.paytm.com/v2/h/paytm-homepage-test" : "https://storefront.paytm.com/v2/h/paytm-homepage", "homepagetesturl")) {
            Toast.makeText(CJRJarvisApplication.getAppContext(), "Something went wrong while changing the URL", 0).show();
        } else {
            this.njNibPNp.eImdmIyv("homePageTestUrl", z10, false);
            Toast.makeText(CJRJarvisApplication.getAppContext(), z10 ? "Home Page test URL is set from next launch" : "Home Page production URL is set from next launch", 1).show();
        }
    }

    public final /* synthetic */ void pLwVUFgf(View view) {
        gYrer6();
    }

    public final /* synthetic */ void qOG2riO(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv(SFConstants.IGNORE_JS_FILE_IN_OM_SDK, z10, false);
    }

    public final String rIHX3(String str) {
        return net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).bsO5Vo(str, "", false);
    }

    public final /* synthetic */ void rVVCuD(View view) {
        finish();
    }

    public final /* synthetic */ void rpQQ1bZ(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv("disable_lighter_api_call_push", z10, false);
    }

    public final void sKXAQ1t(String str, String str2) {
        net.one97.paytm.utils.CPitRVD.eszJ2B0a(CJRJarvisApplication.getAppContext()).wtGiK9b(str2, str, false);
    }

    public final /* synthetic */ void t6vEnjR(CompoundButton compoundButton, boolean z10) {
        if (!z10) {
            dUMDR3("https://storefront.paytm.com/v2/h/paytm-homepage", "homepagemockurl");
            this.njNibPNp.eImdmIyv("homePageMockUrl", false, false);
        } else {
            nQhc4EwB(this.vo5p9AUA, false, this.zYD7SXW6);
            this.njNibPNp.eImdmIyv("homePageTestUrl", false, false);
            dUMDR3("https://8aa40e15-6798-4913-9e04-6c8b5aa71f98.mock.pstmn.io/homeTest", "homepagemockurl");
            this.njNibPNp.eImdmIyv("homePageMockUrl", true, false);
        }
    }

    public final String utI2b6(String str) {
        if (str == null) {
            return "";
        }
        String strReplaceAll = str.trim().replaceAll("[\\u200B-\\u200D\\uFEFF]", "").replaceAll("\\s+", " ").replaceAll("\\n", "").replaceAll("\\r", "").replaceAll("\\t", "");
        strReplaceAll.length();
        strReplaceAll.substring(0, Math.min(20, strReplaceAll.length()));
        return strReplaceAll;
    }

    public final /* synthetic */ void uvpAZ(JSONException jSONException) {
        Toast.makeText(this, "Error parsing JSON structure: " + jSONException.getMessage(), 0).show();
    }

    public final /* synthetic */ void v5dmPkk(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv("enforceDeeplinkUrlAllowlist", z10, false);
        p425np.RFQ3AA8.eszJ2B0a.rjljd6i();
    }

    public final /* synthetic */ void v8p4FNN(Exception exc) {
        Toast.makeText(this, "Error updating cache: " + exc.getMessage(), 0).show();
    }

    public final /* synthetic */ void vuQglJb(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv("ignoreDarkBottomTabMock", z10, false);
    }

    public final /* synthetic */ void wF4dOnYr(CompoundButton compoundButton, boolean z10) {
        this.njNibPNp.eImdmIyv("ignoreLightBottomTabMock", z10, false);
    }

    public final /* synthetic */ void x1WJE9FH(View view) {
        new DebugPreferenceActivity.MY3jR.C1577MY3jR(false).show(getSupportFragmentManager(), "CacheDeleteDialogFragment");
    }

    public final /* synthetic */ void xcLzV(EditText editText, Dialog dialog, View view) {
        String string = editText.getText().toString();
        if (TextUtils.isEmpty(string)) {
            Toast.makeText(this, "Please enter reminder data", 0).show();
            return;
        }
        if (!string.trim().startsWith("{")) {
            Toast.makeText(this, "Please enter valid JSON format starting with '{'", 1).show();
            return;
        }
        try {
            String strUtI2b6 = utI2b6(string);
            strUtI2b6.substring(0, Math.min(50, strUtI2b6.length()));
            new JSONObject(strUtI2b6);
            dJso1(strUtI2b6);
            dialog.dismiss();
        } catch (JSONException e10) {
            e10.getMessage();
            Toast.makeText(this, "Invalid JSON format. Please check your input.", 1).show();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ String[] njNibPNp;

        public MY3jR(String[] strArr) {
            this.njNibPNp = strArr;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            SfHomeDebugActivity.this.njNibPNp.wtGiK9b("MockDarkLandingScreen", this.njNibPNp[i10], false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }
}
