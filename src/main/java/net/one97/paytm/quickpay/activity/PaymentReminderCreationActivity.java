package net.one97.paytm.quickpay.activity;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.quick_pay.Payload;
import net.one97.paytm.common.entity.quick_pay.QuickListResponse;
import net.one97.paytm.common.entity.quick_pay.QuickPayAddResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.wallet.RecentSendMoney;
import net.one97.paytm.common.widgets.CJRFlowLayout;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.quickpay.widget.datetimepicker.view.DateTimeView;
import net.one97.paytm.utils.GJpNs6;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class PaymentReminderCreationActivity extends QuickPaymentActivity implements View.OnClickListener, p661vl.AAnYcst, GJpNs6.AAnYcst, androidx.loader.app.MY3jR.InterfaceC0617MY3jR {
    public String aunfN;
    public LinearLayout bBHqyf;
    public LottieAnimationView c7YX1WU9;
    public ArrayList cOkM2;
    public LinearLayout ca3iT;
    public int dUMDR3;
    public boolean egwiL;
    public TextView fdmP9GD;
    public String gWHlGdCk;
    public AutoCompleteTextView gmzPK;
    public int gzG2nSGx;
    public StaggeredGridLayoutManager hPPIn;
    public String iAc5tE;
    public String iKLSkMU1;
    public boolean jac3rpKK;
    public String jjhZYMmG;
    public String kTQyJgB;
    public EditText lw3QOa;
    public TextView lxTJQA;
    public String mmRtg;
    public CJRHomePageItem nhkrxQ;
    public String pl7gz;
    public CJRFlowLayout qIFPdAS;
    public SFMiYa qLTwSRg;
    public String qfNLGfG;
    public RelativeLayout rIHX3;
    public String rNBr2J6;
    public RelativeLayout rVVCuD;
    public LinearLayout sRtu3PUY;
    public boolean tsE7SX;
    public String unpHX;
    public int utI2b6;
    public View vo5p9AUA;
    public TextView vskcqLTQ;
    public net.one97.paytm.quickpay.adapter.MY3jR vzUOf;
    public String xDFeab8G;
    public ImageView xINpNt2d;
    public RecyclerView xnFvJEz;
    public ExpandableListView ytgMq;
    public ImageView zYD7SXW6;
    public LinearLayout zigsCJW;
    public final char pz7TsV = ' ';
    public final int dNE3s = 202;
    public String i2VlO = Ac.RFQ3AA8.GTM_KEY_MOBILE;
    public final int kEFka3 = 201;
    public ArrayList tEbMphw = new ArrayList();
    public String jG3Kcwxd = "Error";
    public String pLwVUFgf = "Something went wrong";
    public View.OnFocusChangeListener x7Pg0Y = new N1vNRFSd();
    public TextWatcher lMYBjm1Z = new XbU7b();
    public TextWatcher fhDfH = new Bv3FS();
    public AdapterView.OnItemClickListener xKNXp = new VVpVRy();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ View njNibPNp;

        public AAnYcst(View view) {
            this.njNibPNp = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) this.njNibPNp.getTag();
            if (cJRHomePageItem != null) {
                if (TextUtils.isEmpty(cJRHomePageItem.getName()) || cJRHomePageItem.getName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    PaymentReminderCreationActivity.this.nhkrxQ = null;
                } else {
                    PaymentReminderCreationActivity.this.nhkrxQ = cJRHomePageItem;
                }
                PaymentReminderCreationActivity.this.xcLzV(cJRHomePageItem);
                PaymentReminderCreationActivity.this.uvpAZ(cJRHomePageItem.isOther());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements PaytmCommonApiListener {
        public GU39Hcg() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            try {
                PaymentReminderCreationActivity.this.sRtu3PUY.setVisibility(8);
                PaymentReminderCreationActivity.this.rIHX3.setVisibility(0);
                PaymentReminderCreationActivity.this.sRtu3PUY.setVisibility(8);
            } catch (Exception unused) {
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof CJRHomePageV2) || iJRPaytmDataModel == null) {
                return;
            }
            net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().yxejkub((CJRHomePageV2) iJRPaytmDataModel);
            PaymentReminderCreationActivity.this.sRtu3PUY.setVisibility(8);
            PaymentReminderCreationActivity.this.rIHX3.setVisibility(0);
            PaymentReminderCreationActivity.this.sRtu3PUY.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements PaytmCommonApiListener {
        public final /* synthetic */ StandingInstructionList njNibPNp;

        public JQAVH(StandingInstructionList standingInstructionList) {
            this.njNibPNp = standingInstructionList;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            PaymentReminderCreationActivity.this.removeProgressDialog();
            if (networkCustomError != null && (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 403)) {
                UvR31Td.wtGiK9b(PaymentReminderCreationActivity.this, null, null, networkCustomError, false, false);
                return;
            }
            String str = new String(networkCustomError.networkResponse.data);
            if (TextUtils.isEmpty(str)) {
                PaymentReminderCreationActivity paymentReminderCreationActivity = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity.gmzPK(paymentReminderCreationActivity.jG3Kcwxd, PaymentReminderCreationActivity.this.pLwVUFgf);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.has("responseMessage")) {
                    PaymentReminderCreationActivity paymentReminderCreationActivity2 = PaymentReminderCreationActivity.this;
                    paymentReminderCreationActivity2.gmzPK(paymentReminderCreationActivity2.jG3Kcwxd, PaymentReminderCreationActivity.this.pLwVUFgf);
                    return;
                }
                String string = jSONObject.getString("responseMessage");
                if (TextUtils.isEmpty(string)) {
                    PaymentReminderCreationActivity paymentReminderCreationActivity3 = PaymentReminderCreationActivity.this;
                    paymentReminderCreationActivity3.gmzPK(paymentReminderCreationActivity3.jG3Kcwxd, PaymentReminderCreationActivity.this.pLwVUFgf);
                } else {
                    PaymentReminderCreationActivity paymentReminderCreationActivity4 = PaymentReminderCreationActivity.this;
                    paymentReminderCreationActivity4.gmzPK(paymentReminderCreationActivity4.jG3Kcwxd, string);
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            PaymentReminderCreationActivity.this.removeProgressDialog();
            if (!(iJRPaytmDataModel instanceof QuickPayAddResponse)) {
                PaymentReminderCreationActivity paymentReminderCreationActivity = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity.gmzPK(paymentReminderCreationActivity.jG3Kcwxd, PaymentReminderCreationActivity.this.pLwVUFgf);
                return;
            }
            QuickPayAddResponse quickPayAddResponse = (QuickPayAddResponse) iJRPaytmDataModel;
            if (quickPayAddResponse.getResponseCode() == 200) {
                this.njNibPNp.setId(String.valueOf(quickPayAddResponse.getPayload().getSiId()));
                PaymentReminderCreationActivity.this.vuQglJb(this.njNibPNp.getId());
            } else {
                String responseMessage = quickPayAddResponse.getResponseMessage();
                PaymentReminderCreationActivity paymentReminderCreationActivity2 = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity2.gmzPK(paymentReminderCreationActivity2.jG3Kcwxd, responseMessage);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public final /* synthetic */ View njNibPNp;

        public LNd998w(View view) {
            this.njNibPNp = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) this.njNibPNp.getTag();
            if (cJRHomePageItem != null) {
                if (TextUtils.isEmpty(cJRHomePageItem.getName()) || cJRHomePageItem.getName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    PaymentReminderCreationActivity.this.nhkrxQ = null;
                } else {
                    PaymentReminderCreationActivity.this.nhkrxQ = cJRHomePageItem;
                }
                PaymentReminderCreationActivity.this.xcLzV(cJRHomePageItem);
                PaymentReminderCreationActivity.this.uvpAZ(cJRHomePageItem.isOther());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements PaytmCommonApiListener {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements QuickPaymentActivity.W7Cnq5 {
            public MY3jR() {
            }

            @Override // net.one97.paytm.quickpay.activity.QuickPaymentActivity.W7Cnq5
            public void eszJ2B0a() {
                PaymentReminderCreationActivity.this.setResult(-1);
                PaymentReminderCreationActivity.this.finish();
            }
        }

        public Lx1jI() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            PaymentReminderCreationActivity.this.removeProgressDialog();
            PaymentReminderCreationActivity paymentReminderCreationActivity = PaymentReminderCreationActivity.this;
            paymentReminderCreationActivity.gmzPK(paymentReminderCreationActivity.jG3Kcwxd, PaymentReminderCreationActivity.this.pLwVUFgf);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            PaymentReminderCreationActivity.this.removeProgressDialog();
            if (iJRPaytmDataModel == null) {
                PaymentReminderCreationActivity paymentReminderCreationActivity = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity.gmzPK(paymentReminderCreationActivity.jG3Kcwxd, PaymentReminderCreationActivity.this.pLwVUFgf);
                return;
            }
            QuickListResponse quickListResponse = (QuickListResponse) iJRPaytmDataModel;
            Payload payload = quickListResponse.getPayload();
            if (payload == null || payload.getStandingInstructionList() == null || payload.getStandingInstructionList().size() <= 0) {
                String responseMessage = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage)) {
                    responseMessage = PaymentReminderCreationActivity.this.pLwVUFgf;
                }
                PaymentReminderCreationActivity paymentReminderCreationActivity2 = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity2.gmzPK(paymentReminderCreationActivity2.jG3Kcwxd, responseMessage);
                return;
            }
            StandingInstructionList standingInstructionList = payload.getStandingInstructionList().get(0);
            if (standingInstructionList != null) {
                p540rl.MY3jR.eszJ2B0a(PaymentReminderCreationActivity.this, standingInstructionList);
                PaymentReminderCreationActivity paymentReminderCreationActivity3 = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity3.nimiGA(paymentReminderCreationActivity3, paymentReminderCreationActivity3.getResources().getString(R.string.qp_save_successfully), new MY3jR());
            } else {
                String responseMessage2 = quickListResponse.getResponseMessage();
                if (TextUtils.isEmpty(responseMessage2)) {
                    responseMessage2 = PaymentReminderCreationActivity.this.pLwVUFgf;
                }
                PaymentReminderCreationActivity paymentReminderCreationActivity4 = PaymentReminderCreationActivity.this;
                paymentReminderCreationActivity4.gmzPK(paymentReminderCreationActivity4.jG3Kcwxd, responseMessage2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ EditText njNibPNp;

        public MY3jR(EditText editText) {
            this.njNibPNp = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) PaymentReminderCreationActivity.this.getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(this.njNibPNp, 1);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnFocusChangeListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                PaymentReminderCreationActivity.this.findViewById(R.id.payment_reminder_separator_view).setBackgroundColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_b8c2cb));
                PaymentReminderCreationActivity.this.vo5p9AUA.setBackgroundColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_00b9f5));
            } else if (TextUtils.isEmpty(PaymentReminderCreationActivity.this.gmzPK.getText().toString())) {
                PaymentReminderCreationActivity.this.vo5p9AUA.setBackgroundColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_b8c2cb));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnFocusChangeListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (!z10) {
                PaymentReminderCreationActivity.this.findViewById(R.id.payment_reminder_separator_view).setBackgroundColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_b8c2cb));
            } else {
                PaymentReminderCreationActivity.this.vo5p9AUA.setBackgroundColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_b8c2cb));
                PaymentReminderCreationActivity.this.findViewById(R.id.payment_reminder_separator_view).setBackgroundColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_00b9f5));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa extends AsyncTask {
        public WeakReference eszJ2B0a;

        public SFMiYa(PaymentReminderCreationActivity paymentReminderCreationActivity) {
            this.eszJ2B0a = new WeakReference(paymentReminderCreationActivity);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r10) {
            super.onPostExecute(r10);
            if (this.eszJ2B0a.get() == null || isCancelled() || ((PaymentReminderCreationActivity) this.eszJ2B0a.get()).vzUOf == null) {
                return;
            }
            ((PaymentReminderCreationActivity) this.eszJ2B0a.get()).vzUOf.zPJpxWz(((PaymentReminderCreationActivity) this.eszJ2B0a.get()).tEbMphw);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Cursor... cursorArr) {
            try {
                Cursor cursor = cursorArr[0];
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                cursor.moveToFirst();
                while (!cursor.isAfterLast() && !isCancelled()) {
                    String string = cursor.getString(cursor.getColumnIndex("display_name"));
                    String string2 = cursor.getString(cursor.getColumnIndex("data1"));
                    CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
                    String strRemoveSpaceAndBracketP2P = cJRWalletUtility.removeSpaceAndBracketP2P((Activity) this.eszJ2B0a.get(), string2);
                    if (strRemoveSpaceAndBracketP2P.length() > 10) {
                        strRemoveSpaceAndBracketP2P = cJRWalletUtility.filterMobileNumberP2P((Activity) this.eszJ2B0a.get(), strRemoveSpaceAndBracketP2P);
                    }
                    if (PaymentReminderCreationActivity.isValidMobile(strRemoveSpaceAndBracketP2P)) {
                        if (!arrayList2.contains(string)) {
                            arrayList2.add(string);
                            arrayList3.add(strRemoveSpaceAndBracketP2P);
                            arrayList.add(new RecentSendMoney(string, strRemoveSpaceAndBracketP2P));
                        } else if (!arrayList3.contains(strRemoveSpaceAndBracketP2P)) {
                            arrayList3.add(strRemoveSpaceAndBracketP2P);
                            arrayList.add(new RecentSendMoney(string, strRemoveSpaceAndBracketP2P));
                        }
                    }
                    cursor.moveToNext();
                }
                if (this.eszJ2B0a.get() == null) {
                    return null;
                }
                ((PaymentReminderCreationActivity) this.eszJ2B0a.get()).tEbMphw.addAll(arrayList);
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            if (this.eszJ2B0a.get() != null) {
                ((PaymentReminderCreationActivity) this.eszJ2B0a.get()).qLTwSRg = null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements AdapterView.OnItemClickListener {
        public VVpVRy() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            IJRDataModel item = ((net.one97.paytm.quickpay.adapter.MY3jR) adapterView.getAdapter()).getItem(i10);
            if (item != null && (item instanceof RecentSendMoney)) {
                RecentSendMoney recentSendMoney = (RecentSendMoney) item;
                CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
                String strRemoveSpaceAndBracketP2P = cJRWalletUtility.removeSpaceAndBracketP2P(PaymentReminderCreationActivity.this, recentSendMoney.getPhoneNumber());
                if (strRemoveSpaceAndBracketP2P.length() > 10) {
                    strRemoveSpaceAndBracketP2P = cJRWalletUtility.filterMobileNumberP2P(PaymentReminderCreationActivity.this, strRemoveSpaceAndBracketP2P);
                }
                if (PaymentReminderCreationActivity.isValidMobile(strRemoveSpaceAndBracketP2P)) {
                    PaymentReminderCreationActivity.this.i2VlO = "RECENT_NUMBER";
                    PaymentReminderCreationActivity.this.fdmP9GD.setVisibility(8);
                    if (strRemoveSpaceAndBracketP2P.length() > 5) {
                        String string = new StringBuilder(strRemoveSpaceAndBracketP2P).insert(5, ' ').toString();
                        PaymentReminderCreationActivity.this.egwiL = true;
                        PaymentReminderCreationActivity.this.gmzPK.setText(string);
                        PaymentReminderCreationActivity.this.gmzPK.setSelection(string.length());
                    } else {
                        PaymentReminderCreationActivity.this.egwiL = true;
                        PaymentReminderCreationActivity.this.gmzPK.setText(strRemoveSpaceAndBracketP2P);
                        PaymentReminderCreationActivity.this.gmzPK.setSelection(strRemoveSpaceAndBracketP2P.length());
                    }
                    if (TextUtils.isEmpty(recentSendMoney.getName())) {
                        PaymentReminderCreationActivity.this.vskcqLTQ.setVisibility(8);
                    } else {
                        PaymentReminderCreationActivity.this.vskcqLTQ.setVisibility(0);
                        PaymentReminderCreationActivity.this.vskcqLTQ.setText(recentSendMoney.getName());
                    }
                    PaymentReminderCreationActivity.this.hideKeyboard();
                } else {
                    PaymentReminderCreationActivity.this.fdmP9GD.setVisibility(0);
                    PaymentReminderCreationActivity.this.fdmP9GD.setText(PaymentReminderCreationActivity.this.getString(R.string.p2p_phone_number_selection_error));
                }
            }
            PaymentReminderCreationActivity.this.ca3iT.setVisibility(8);
            PaymentReminderCreationActivity.this.bBHqyf.setVisibility(0);
            PaymentReminderCreationActivity.this.gmzPK.setSelection(PaymentReminderCreationActivity.this.gmzPK.getText().length());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements TextView.OnEditorActionListener {
        public W7Cnq5() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            if (i10 == 6) {
                return PaymentReminderCreationActivity.this.wF4dOnYr();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideKeyboard() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    private void init() {
        this.vo5p9AUA = findViewById(R.id.phone_number_separator_view);
        this.gmzPK = (AutoCompleteTextView) findViewById(R.id.p2p_cp_contact_et);
        this.qIFPdAS = (CJRFlowLayout) findViewById(R.id.flow_to_lyt);
        this.vskcqLTQ = (TextView) findViewById(R.id.contact_name_txt);
        this.rVVCuD = (RelativeLayout) findViewById(R.id.view_container_done);
        if (this.tsE7SX) {
            ((TextView) findViewById(R.id.qp_country_code_tv)).setText(getString(R.string.rs_symbol));
            ((TextView) findViewById(R.id.qp_country_code_tv)).setTextColor(getResources().getColor(R.color.black));
            ((TextView) findViewById(R.id.txt_header)).setText(getString(R.string.payment_reminder_from_post_txn_header, p497q7.Lx1jI.dPwO8aR(this.xDFeab8G)));
            this.gmzPK.setHint((CharSequence) null);
            this.gmzPK.setText(this.jjhZYMmG);
            if (!TextUtils.isEmpty(this.jjhZYMmG)) {
                this.gmzPK.setSelection(this.jjhZYMmG.length());
            }
            ImageView imageView = (ImageView) findViewById(R.id.p2p_cp_contact_iv);
            this.xINpNt2d = imageView;
            imageView.setVisibility(8);
            this.vskcqLTQ.setVisibility(8);
            findViewById(R.id.p2p_cp_recent_tv).setVisibility(8);
        } else {
            ((TextView) findViewById(R.id.txt_header)).setText(getString(R.string.qp_heading_creation));
            ((TextView) findViewById(R.id.qp_country_code_tv)).setText("+91");
            ((TextView) findViewById(R.id.qp_country_code_tv)).setTextColor(getResources().getColor(R.color.color_b8c2cb));
            this.gmzPK.addTextChangedListener(this.lMYBjm1Z);
            this.gmzPK.setOnFocusChangeListener(this.x7Pg0Y);
            this.gmzPK.setThreshold(1);
            ImageView imageView2 = (ImageView) findViewById(R.id.p2p_cp_contact_iv);
            this.xINpNt2d = imageView2;
            imageView2.setOnClickListener(this);
        }
        TextView textView = (TextView) findViewById(R.id.enter_number_tv);
        this.fdmP9GD = textView;
        textView.setVisibility(8);
        ImageView imageView3 = (ImageView) findViewById(R.id.p2p_cp_clear_iv);
        this.zYD7SXW6 = imageView3;
        imageView3.setVisibility(8);
        this.zYD7SXW6.setOnClickListener(this);
        this.rVVCuD.setOnClickListener(this);
        ((LinearLayout) findViewById(R.id.qpe_date_tym_ll)).addView(new DateTimeView(this, getSupportFragmentManager(), this).getDateView());
        this.zigsCJW = (LinearLayout) findViewById(R.id.so_cp_recent_ll);
        this.xnFvJEz = (RecyclerView) findViewById(R.id.so_horizontal_recent_rv);
        this.sRtu3PUY = (LinearLayout) findViewById(R.id.progress_dialog);
        this.rIHX3 = (RelativeLayout) findViewById(R.id.qp_types);
        this.hPPIn = new StaggeredGridLayoutManager(3, 1);
        this.lw3QOa = (EditText) findViewById(R.id.edt_enter_qp);
        this.ca3iT = (LinearLayout) findViewById(R.id.contact_picker_container);
        this.ytgMq = (ExpandableListView) findViewById(R.id.p2p_contact_elv);
        this.bBHqyf = (LinearLayout) findViewById(R.id.container);
        TextView textView2 = (TextView) findViewById(R.id.qp_add_tv);
        this.lxTJQA = textView2;
        textView2.setOnClickListener(this);
        this.c7YX1WU9 = (LottieAnimationView) findViewById(R.id.dot_progress_bar);
        findViewById(R.id.back_arrow).setOnClickListener(this);
        this.lw3QOa.setOnEditorActionListener(new W7Cnq5());
    }

    public static boolean isValidMobile(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (Integer.parseInt(String.valueOf(str.charAt(0))) > 4 && str.length() == 10) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    /* JADX INFO: renamed from: b1ifR025, reason: merged with bridge method [inline-methods] */
    public void ax4dV(pefphh2.RFQ3AA8 rfq3aa8, Cursor cursor) {
        if (cursor != null && this.qLTwSRg == null) {
            SFMiYa sFMiYa = new SFMiYa(this);
            this.qLTwSRg = sFMiYa;
            sFMiYa.execute(cursor);
        }
    }

    public final void contactPicked(Intent intent) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = getContentResolver().query(intent.getData(), null, null, null, null);
                cursorQuery.moveToFirst();
                int columnIndex = cursorQuery.getColumnIndex("data1");
                int columnIndex2 = cursorQuery.getColumnIndex("display_name");
                String string = cursorQuery.getString(columnIndex);
                String string2 = cursorQuery.getString(columnIndex2);
                CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
                String strRemoveSpaceAndBracketP2P = cJRWalletUtility.removeSpaceAndBracketP2P(this, string);
                if (strRemoveSpaceAndBracketP2P.length() > 10) {
                    strRemoveSpaceAndBracketP2P = cJRWalletUtility.filterMobileNumberP2P(this, strRemoveSpaceAndBracketP2P);
                }
                this.vskcqLTQ.setText("");
                if (isValidMobile(strRemoveSpaceAndBracketP2P)) {
                    this.fdmP9GD.setVisibility(8);
                    if (strRemoveSpaceAndBracketP2P.length() > 5) {
                        String string3 = new StringBuilder(strRemoveSpaceAndBracketP2P).insert(5, ' ').toString();
                        this.egwiL = true;
                        this.gmzPK.setText(string3);
                        this.gmzPK.setSelection(string3.length());
                    } else {
                        this.egwiL = true;
                        this.gmzPK.setText(strRemoveSpaceAndBracketP2P);
                        this.gmzPK.setSelection(strRemoveSpaceAndBracketP2P.length());
                    }
                    if (TextUtils.isEmpty(string2)) {
                        this.vskcqLTQ.setVisibility(8);
                    } else {
                        this.vskcqLTQ.setText(string2);
                        this.vskcqLTQ.setVisibility(0);
                    }
                } else {
                    if (strRemoveSpaceAndBracketP2P.length() > 5) {
                        strRemoveSpaceAndBracketP2P = new StringBuilder(strRemoveSpaceAndBracketP2P).insert(5, ' ').toString();
                    }
                    this.egwiL = true;
                    this.gmzPK.setText(strRemoveSpaceAndBracketP2P);
                    AutoCompleteTextView autoCompleteTextView = this.gmzPK;
                    autoCompleteTextView.setSelection(autoCompleteTextView.getText().length());
                    this.fdmP9GD.setVisibility(0);
                    this.fdmP9GD.setText(getString(R.string.p2p_phone_number_selection_error));
                    this.vskcqLTQ.setVisibility(8);
                }
                if (cursorQuery.isClosed()) {
                    return;
                }
                cursorQuery.close();
            } catch (Exception e10) {
                e10.getMessage();
                if (0 == 0 || cursor.isClosed()) {
                    return;
                }
                cursor.close();
            }
        } catch (Throwable th2) {
            if (0 == 0 || cursor.isClosed()) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    public final void d2pAT() {
        this.tsE7SX = getIntent().getBooleanExtra(p497q7.SFMiYa.IS_CALLED_FROM_POSTTXN_SCREEN, false);
        this.rNBr2J6 = getIntent().getStringExtra(p497q7.SFMiYa.QUICK_MOBILE_NUMBER);
        this.gWHlGdCk = getIntent().getStringExtra("account_number");
        this.mmRtg = getIntent().getStringExtra("vpa");
        this.jjhZYMmG = getIntent().getStringExtra(p497q7.SFMiYa.QUICK_AMOUNT);
        this.xDFeab8G = getIntent().getStringExtra(p497q7.SFMiYa.TAG_NAME);
        this.qfNLGfG = getIntent().getStringExtra(p497q7.SFMiYa.TAG_URL);
        this.iKLSkMU1 = getIntent().getStringExtra(p497q7.SFMiYa.ACCOUNT_HOLDER_NAME);
        this.pl7gz = getIntent().getStringExtra(p497q7.SFMiYa.QUICK_PAY_MODE);
        this.iAc5tE = getIntent().getStringExtra("ifsc_code");
        this.kTQyJgB = getIntent().getStringExtra("bank_name");
    }

    public final void e6J7pX() {
        net.one97.paytm.quickpay.adapter.MY3jR mY3jR = new net.one97.paytm.quickpay.adapter.MY3jR(this, this.tEbMphw);
        this.vzUOf = mY3jR;
        this.gmzPK.setAdapter(mY3jR);
        this.gmzPK.setOnItemClickListener(this.xKNXp);
    }

    public final void fUgw8K() {
        HashMap map = new HashMap();
        map.put("ssotoken", O0DWnU.oZ7qYn(this));
        map.put("Content-Type", "application/json");
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, GTMLoader.pGHyP().mO2eijT("categoryUrl"), new GU39Hcg(), map, null, CJRCommonNetworkCall.MethodType.POST, null, new CJRHomePageV2(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        if (!p497q7.LNd998w.dhljW(this)) {
            xINpNt2d();
            return;
        }
        ArrayList arrayList = this.cOkM2;
        if (arrayList == null || arrayList.isEmpty()) {
            this.sRtu3PUY.setVisibility(0);
        }
        cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
    }

    public final void fuOP47Cb(ArrayList arrayList) {
        CJRFlowLayout cJRFlowLayout = this.qIFPdAS;
        if (cJRFlowLayout != null && cJRFlowLayout.getChildCount() > 0) {
            this.qIFPdAS.removeAllViews();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) it2.next();
            View viewInflate = getLayoutInflater().inflate(R.layout.row_default_payment_reminder, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.txt_payment_reminder);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ic_add_qp);
            int iF4bPf = p497q7.LNd998w.f4bPf(this);
            this.dUMDR3 = iF4bPf;
            int i10 = iF4bPf / 4;
            this.utI2b6 = i10;
            viewInflate.setPadding(i10, i10 + 10, i10, 0);
            if (cJRHomePageItem.isOther()) {
                textView.setText(getString(R.string.qp_add_other));
                imageView.setVisibility(0);
            } else {
                textView.setText(cJRHomePageItem.getName());
                imageView.setVisibility(8);
            }
            viewInflate.setTag(cJRHomePageItem);
            this.qIFPdAS.addView(viewInflate);
            CJRFlowLayout cJRFlowLayout2 = this.qIFPdAS;
            int i11 = this.utI2b6;
            cJRFlowLayout2.setPadding(i11, i11, i11, 0);
            viewInflate.setOnClickListener(new AAnYcst(viewInflate));
        }
    }

    public final void j22Ow9vN() {
        StandingInstructionList standingInstructionList = new StandingInstructionList();
        String string = this.vskcqLTQ.getText().toString();
        String strReplace = this.rNBr2J6;
        String string2 = this.gmzPK.getText().toString();
        if (TextUtils.isEmpty(string2)) {
            this.gmzPK.setError(getString(R.string.enter_amount));
            this.gmzPK.requestFocus();
            return;
        }
        CJRHomePageItem cJRHomePageItem = this.nhkrxQ;
        if (cJRHomePageItem == null) {
            Toast.makeText(this, getString(R.string.qp_reminder_type), 1).show();
            return;
        }
        if (cJRHomePageItem != null && TextUtils.isEmpty(cJRHomePageItem.getName()) && this.nhkrxQ.getName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            Toast.makeText(this, getString(R.string.qp_reminder_type), 1).show();
            return;
        }
        if (TextUtils.isEmpty(this.aunfN)) {
            Toast.makeText(this, getString(R.string.qp_reminder_type), 1).show();
            return;
        }
        if (!TextUtils.isEmpty(strReplace)) {
            strReplace = strReplace.replace(" ", "");
            String strFk0tr = p497q7.LNd998w.fk0tr(this);
            if (!TextUtils.isEmpty(strFk0tr) && strReplace.contains(strFk0tr)) {
                Toast.makeText(this, getString(R.string.qp_user_pay_num_same_error), 1).show();
                return;
            }
        }
        standingInstructionList.setType("QUICK_PAYMENTS");
        if (!TextUtils.isEmpty(string)) {
            standingInstructionList.setReminderDisplayName(string);
        }
        SupportingData supportingData = new SupportingData();
        if (!TextUtils.isEmpty(strReplace)) {
            supportingData.setBeneficiaryMobileNumber(strReplace);
            if (TextUtils.isEmpty(string)) {
                standingInstructionList.setReminderDisplayName(this.rNBr2J6);
            }
        } else if (!TextUtils.isEmpty(this.mmRtg)) {
            supportingData.setBeneficiaryUpiAddress(this.mmRtg);
            supportingData.setBeneficiaryName(this.xDFeab8G);
            supportingData.setBeneficiaryMobileNumber(null);
            supportingData.setBeneficiaryAccountNumber(null);
            supportingData.setBeneficiaryIfscCode(null);
            supportingData.setBeneficiaryBankName(null);
            if (TextUtils.isEmpty(string)) {
                standingInstructionList.setReminderDisplayName(this.xDFeab8G);
            }
        } else if (!TextUtils.isEmpty(this.gWHlGdCk)) {
            supportingData.setBeneficiaryAccountNumber(this.gWHlGdCk);
            supportingData.setBeneficiaryIfscCode(this.iAc5tE);
            supportingData.setBeneficiaryName(this.iKLSkMU1);
            supportingData.setBeneficiaryBankName(this.kTQyJgB);
            supportingData.setBeneficiaryMobileNumber(null);
            supportingData.setBeneficiaryUpiAddress(null);
            if (TextUtils.isEmpty(string)) {
                standingInstructionList.setReminderDisplayName(this.iKLSkMU1);
            }
        }
        supportingData.setTagUrl(this.qfNLGfG);
        supportingData.setTagName(this.nhkrxQ.getName());
        supportingData.setTagUrl(this.jac3rpKK ? "" : this.nhkrxQ.getImageUrl());
        supportingData.setTagId(this.jac3rpKK ? "" : this.nhkrxQ.getListId());
        supportingData.setPaymentType(SFConstants.PAYTM_CONSUMER);
        supportingData.setStoreFrontTitle(this.jac3rpKK ? "" : this.nhkrxQ.getSubtitle());
        standingInstructionList.setSupportingData(supportingData);
        standingInstructionList.setEnablePaymentsReminder(true);
        standingInstructionList.setReminderTimeRange("9-23");
        standingInstructionList.setReminderDayOfWeek(null);
        standingInstructionList.setReminderDateIndex(this.aunfN);
        standingInstructionList.setReminderFrequency("monthly");
        standingInstructionList.setStartDate(null);
        standingInstructionList.setNextReminderDate(null);
        standingInstructionList.setAmount(string2);
        jLPNJQ(standingInstructionList);
    }

    public final void jLPNJQ(StandingInstructionList standingInstructionList) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("addQuickPaymentUrl");
        if (URLUtil.isValidUrl(strMO2eijT)) {
            HashMap map = new HashMap();
            map.put("Authorization", O0DWnU.oZ7qYn(this));
            map.put("Content-Type", "application/json");
            try {
                JSONObject jSONObject = new JSONObject(new Gson().toJson(standingInstructionList));
                showProgressDialog(this, getResources().getString(R.string.loading));
                p601tl.LNd998w.aXYSYCVY(this, strMO2eijT, new JQAVH(standingInstructionList), map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new QuickPayAddResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT).performNetworkRequest();
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
    }

    public final void jMJwZ(ArrayList arrayList) {
        fuOP47Cb(((CJRHomePageLayoutV2) arrayList.get(0)).getHomePageItemList());
    }

    public final void kZTVc(boolean z10) {
        for (int i10 = 0; i10 < this.qIFPdAS.getChildCount(); i10++) {
            View childAt = this.qIFPdAS.getChildAt(i10);
            if (childAt != null) {
                CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) childAt.getTag();
                if (cJRHomePageItem.getName() != null && (cJRHomePageItem.getName().equalsIgnoreCase("") || cJRHomePageItem.getName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL))) {
                    if (z10) {
                        childAt.setAlpha(1.0f);
                    } else {
                        childAt.setAlpha(0.3f);
                    }
                }
            }
        }
    }

    @Override // p661vl.AAnYcst
    public void leZeY(String str, int i10) {
        this.gzG2nSGx = i10;
        this.aunfN = str;
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public pefphh2.RFQ3AA8 oG3PNj(int i10, Bundle bundle) {
        return new pefphh2.AAnYcst(this, ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"display_name", "data1"}, null, null, "display_name");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 202) {
            contactPicked(intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.p2p_cp_clear_iv) {
            this.gmzPK.setText("");
            this.vskcqLTQ.setVisibility(8);
            return;
        }
        if (id2 == R.id.p2p_cp_contact_iv) {
            try {
                startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 202);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (id2 == R.id.qp_add_tv) {
            if (this.tsE7SX) {
                j22Ow9vN();
                return;
            } else {
                rpQQ1bZ();
                return;
            }
        }
        if (id2 == R.id.back_arrow) {
            finish();
        } else if (id2 == R.id.view_container_done) {
            wF4dOnYr();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lyt_payment_reminder_creation);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        d2pAT();
        init();
        qOG2riO();
        x1WJE9FH();
        setStatusBarColor(getResources().getColor(R.color.white));
        net.one97.paytm.gtm.LNd998w.wsnPLH(Ac.RFQ3AA8.GTM_APPVIEW_PERSONAL_PAYMENT, "homescreen", this);
        if (!this.tsE7SX) {
            e6J7pX();
        }
        ArrayList arrayListZDWsfFRp = net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().zDWsfFRp();
        this.cOkM2 = arrayListZDWsfFRp;
        if (arrayListZDWsfFRp == null || arrayListZDWsfFRp.size() <= 1) {
            this.rIHX3.setVisibility(8);
            this.sRtu3PUY.setVisibility(0);
        } else {
            this.rIHX3.setVisibility(0);
            this.sRtu3PUY.setVisibility(8);
            jMJwZ(this.cOkM2);
        }
        fUgw8K();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SFMiYa sFMiYa = this.qLTwSRg;
        if (sFMiYa != null) {
            sFMiYa.cancel(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        if (clipboardManager != null) {
            try {
                if (!clipboardManager.hasPrimaryClip() || clipboardManager.getPrimaryClip().getItemCount() <= 0) {
                    return;
                }
                String strReplaceAll = clipboardManager.getPrimaryClip().getItemAt(0).getText().toString().replaceAll("\\s+", "");
                if (TextUtils.isEmpty(strReplaceAll) || strReplaceAll.length() < 10) {
                    return;
                }
                clipboardManager.setPrimaryClip(ClipData.newPlainText("text", strReplaceAll.substring(strReplaceAll.length() - 10, strReplaceAll.length())));
            } catch (Exception unused) {
            }
        }
    }

    public final void qOG2riO() {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.READ_CONTACTS") != 0) {
            com.paytm.utility.permission.VVpVRy.qLLw0g(this, new String[]{"android.permission.READ_CONTACTS"}, true, com.paytm.utility.permission.VVpVRy.MY3jR.CONTACTS, CJRCommonNetworkCall.VerticalId.PAYMENTS.name(), PaymentReminderCreationActivity.class.getSimpleName(), null, new HicDZW());
        } else {
            getSupportLoaderManager().zDWsfFRp(0, null, this);
        }
    }

    public final void rpQQ1bZ() {
        StandingInstructionList standingInstructionList = new StandingInstructionList();
        String string = this.vskcqLTQ.getText().toString();
        String string2 = this.gmzPK.getText().toString();
        if (!p497q7.Lx1jI.xh7Miikf(TextUtils.isEmpty(string2) ? string2 : string2.replace(" ", ""), this, false) && !this.tsE7SX) {
            this.gmzPK.setError(getString(R.string.enter_valid_mobile_number));
            this.gmzPK.requestFocus();
            return;
        }
        CJRHomePageItem cJRHomePageItem = this.nhkrxQ;
        if (cJRHomePageItem == null) {
            Toast.makeText(this, getString(R.string.qp_reminder_type), 1).show();
            return;
        }
        if (cJRHomePageItem != null && TextUtils.isEmpty(cJRHomePageItem.getName()) && this.nhkrxQ.getName().equalsIgnoreCase(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            Toast.makeText(this, getString(R.string.qp_reminder_type), 1).show();
            return;
        }
        if (TextUtils.isEmpty(this.aunfN)) {
            Toast.makeText(this, getString(R.string.qp_reminder_type), 1).show();
            return;
        }
        String strReplace = string2.replace(" ", "");
        String strFk0tr = p497q7.LNd998w.fk0tr(this);
        if (!TextUtils.isEmpty(strFk0tr) && strReplace.contains(strFk0tr)) {
            Toast.makeText(this, getString(R.string.qp_user_pay_num_same_error), 1).show();
            return;
        }
        standingInstructionList.setType("QUICK_PAYMENTS");
        if (!TextUtils.isEmpty(string)) {
            standingInstructionList.setReminderDisplayName(string);
        }
        SupportingData supportingData = new SupportingData();
        if (!TextUtils.isEmpty(strReplace)) {
            supportingData.setBeneficiaryMobileNumber(strReplace);
            if (TextUtils.isEmpty(string)) {
                standingInstructionList.setReminderDisplayName(strReplace);
            }
        } else if (!TextUtils.isEmpty(this.mmRtg)) {
            supportingData.setBeneficiaryUpiAddress(this.mmRtg);
            supportingData.setBeneficiaryName(this.xDFeab8G);
            supportingData.setBeneficiaryMobileNumber(null);
            supportingData.setBeneficiaryAccountNumber(null);
            supportingData.setBeneficiaryIfscCode(null);
            supportingData.setBeneficiaryBankName(null);
            if (TextUtils.isEmpty(string)) {
                standingInstructionList.setReminderDisplayName(this.xDFeab8G);
            }
        } else if (!TextUtils.isEmpty(this.gWHlGdCk)) {
            supportingData.setBeneficiaryAccountNumber(this.gWHlGdCk);
            supportingData.setBeneficiaryIfscCode(this.iAc5tE);
            supportingData.setBeneficiaryName(this.iKLSkMU1);
            supportingData.setBeneficiaryBankName(this.kTQyJgB);
            supportingData.setBeneficiaryMobileNumber(null);
            supportingData.setBeneficiaryUpiAddress(null);
            if (TextUtils.isEmpty(string)) {
                standingInstructionList.setReminderDisplayName(this.iKLSkMU1);
            }
        }
        supportingData.setTagUrl(this.qfNLGfG);
        supportingData.setTagName(this.nhkrxQ.getName());
        supportingData.setTagUrl(this.jac3rpKK ? "" : this.nhkrxQ.getImageUrl());
        supportingData.setTagId(this.jac3rpKK ? "" : this.nhkrxQ.getListId());
        supportingData.setPaymentType(SFConstants.PAYTM_CONSUMER);
        supportingData.setStoreFrontTitle(this.jac3rpKK ? "" : this.nhkrxQ.getSubtitle());
        standingInstructionList.setSupportingData(supportingData);
        standingInstructionList.setEnablePaymentsReminder(true);
        standingInstructionList.setReminderTimeRange("9-23");
        standingInstructionList.setReminderDayOfWeek(null);
        standingInstructionList.setReminderDateIndex(this.aunfN);
        standingInstructionList.setReminderFrequency("monthly");
        standingInstructionList.setStartDate(null);
        standingInstructionList.setNextReminderDate(null);
        standingInstructionList.setAmount(this.jjhZYMmG);
        jLPNJQ(standingInstructionList);
    }

    public final void t6vEnjR(CJRHomePageItem cJRHomePageItem) {
        if (this.qIFPdAS != null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.row_default_payment_reminder, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.txt_payment_reminder);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ic_add_qp);
            int iF4bPf = p497q7.LNd998w.f4bPf(this);
            this.dUMDR3 = iF4bPf;
            this.utI2b6 = iF4bPf / 4;
            viewInflate.setTag(cJRHomePageItem);
            int i10 = this.utI2b6;
            viewInflate.setPadding(i10, i10 + 10, i10, 0);
            textView.setText(cJRHomePageItem.getName());
            imageView.setVisibility(8);
            CJRFlowLayout cJRFlowLayout = this.qIFPdAS;
            cJRFlowLayout.addView(viewInflate, cJRFlowLayout.getChildCount() - 1);
            CJRFlowLayout cJRFlowLayout2 = this.qIFPdAS;
            int i11 = this.utI2b6;
            cJRFlowLayout2.setPadding(i11, i11, i11, 0);
            viewInflate.setOnClickListener(new LNd998w(viewInflate));
        }
    }

    public final void uvpAZ(boolean z10) {
        if (!z10) {
            this.rVVCuD.setVisibility(8);
            this.jac3rpKK = false;
            this.unpHX = null;
            this.lw3QOa.removeTextChangedListener(this.fhDfH);
            this.lw3QOa.setText((CharSequence) null);
            v5dmPkk(this.lw3QOa);
            return;
        }
        this.rVVCuD.setVisibility(0);
        findViewById(R.id.payment_reminder_separator_view).setVisibility(0);
        v8p4FNN(this.lw3QOa);
        this.lw3QOa.requestFocus();
        this.vo5p9AUA.setBackgroundColor(getResources().getColor(R.color.color_b8c2cb));
        findViewById(R.id.payment_reminder_separator_view).setBackgroundColor(getResources().getColor(R.color.color_00b9f5));
        this.lw3QOa.setOnFocusChangeListener(new RFQ3AA8());
        this.lw3QOa.addTextChangedListener(this.fhDfH);
    }

    public final void v5dmPkk(View view) {
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final void v8p4FNN(EditText editText) {
        editText.postDelayed(new MY3jR(editText), 100L);
    }

    public final void vuQglJb(String str) {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("getQuickPaymentsUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Authorization", O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strMO2eijT + "&siId=" + str, new Lx1jI(), map, null, CJRCommonNetworkCall.MethodType.GET, null, new QuickListResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
    }

    public final boolean wF4dOnYr() {
        if (TextUtils.isEmpty(this.unpHX) || this.unpHX.trim().length() < 4) {
            Toast.makeText(this, "Please enter payment name with more than 4 characters", 1).show();
            return true;
        }
        for (int i10 = 0; i10 < this.qIFPdAS.getChildCount(); i10++) {
            View childAt = this.qIFPdAS.getChildAt(i10);
            if (childAt != null) {
                CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) childAt.getTag();
                if (cJRHomePageItem.getName() != null && !TextUtils.isEmpty(this.unpHX) && cJRHomePageItem.getName().trim().equalsIgnoreCase(this.unpHX.replace(" ", ""))) {
                    Toast.makeText(this, getString(R.string.error_duplicate_tag_name_qp), 1).show();
                    return false;
                }
            }
        }
        CJRHomePageItem cJRHomePageItem2 = new CJRHomePageItem();
        String strTrim = this.unpHX.trim();
        this.unpHX = strTrim;
        cJRHomePageItem2.setName(strTrim);
        t6vEnjR(cJRHomePageItem2);
        this.lw3QOa.setText("");
        this.nhkrxQ = cJRHomePageItem2;
        this.rVVCuD.setVisibility(8);
        xcLzV(cJRHomePageItem2);
        v5dmPkk(this.lw3QOa);
        return false;
    }

    public final void x1WJE9FH() {
        this.c7YX1WU9.setVisibility(0);
        this.c7YX1WU9.setAnimation("Payments-Loader.json");
        this.c7YX1WU9.loop(true);
        this.c7YX1WU9.playAnimation();
    }

    public final void xcLzV(CJRHomePageItem cJRHomePageItem) {
        for (int i10 = 0; i10 < this.qIFPdAS.getChildCount(); i10++) {
            View childAt = this.qIFPdAS.getChildAt(i10);
            if (childAt != null) {
                CJRHomePageItem cJRHomePageItem2 = (CJRHomePageItem) childAt.getTag();
                if (cJRHomePageItem2.getName() == null || !cJRHomePageItem.getName().equalsIgnoreCase(cJRHomePageItem2.getName())) {
                    childAt.setSelected(false);
                    childAt.setAlpha(1.0f);
                    ((TextView) childAt.findViewById(R.id.txt_payment_reminder)).setTextColor(getResources().getColor(R.color.color_00b9f5));
                    ((ImageView) childAt.findViewById(R.id.ic_add_qp)).setSelected(false);
                    ((ImageView) childAt.findViewById(R.id.ic_add_qp)).setVisibility(cJRHomePageItem2.isOther() ? 0 : 8);
                } else {
                    childAt.setSelected(true);
                    childAt.setAlpha(1.0f);
                    ((TextView) childAt.findViewById(R.id.txt_payment_reminder)).setTextColor(getResources().getColor(R.color.white));
                    ((ImageView) childAt.findViewById(R.id.ic_add_qp)).setSelected(true);
                }
            }
        }
    }

    @Override // androidx.loader.app.MY3jR.InterfaceC0617MY3jR
    public void pYrsb(pefphh2.RFQ3AA8 rfq3aa8) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends com.paytm.utility.permission.JQAVH {
        public HicDZW() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
        }
    }

    @Override // net.one97.paytm.utils.GJpNs6.AAnYcst
    public void onItemClick(View view, int i10) {
    }

    @Override // net.one97.paytm.utils.GJpNs6.AAnYcst
    public void zmu1x(View view, int i10) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements TextWatcher {
        public Bv3FS() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null || editable.length() <= 0) {
                PaymentReminderCreationActivity.this.kZTVc(true);
            } else {
                PaymentReminderCreationActivity.this.kZTVc(false);
            }
            PaymentReminderCreationActivity.this.unpHX = editable.toString();
            PaymentReminderCreationActivity.this.jac3rpKK = true;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null || editable.toString().length() == 0) {
                ((TextView) PaymentReminderCreationActivity.this.findViewById(R.id.qp_country_code_tv)).setTextColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.color_b8c2cb));
            } else {
                ((TextView) PaymentReminderCreationActivity.this.findViewById(R.id.qp_country_code_tv)).setTextColor(PaymentReminderCreationActivity.this.getResources().getColor(R.color.black));
            }
            if (!PaymentReminderCreationActivity.this.egwiL) {
                PaymentReminderCreationActivity.this.fdmP9GD.setVisibility(8);
                editable.toString().replace(" ", "").getClass();
                if (editable.length() > 0) {
                    PaymentReminderCreationActivity.this.gmzPK.setHint("");
                    PaymentReminderCreationActivity.this.zYD7SXW6.setVisibility(0);
                } else {
                    PaymentReminderCreationActivity.this.gmzPK.setHint(PaymentReminderCreationActivity.this.getResources().getString(R.string.cp_enter_mobile_numbber));
                    PaymentReminderCreationActivity.this.zYD7SXW6.setVisibility(8);
                }
                if (editable.length() == 6 && ' ' == editable.charAt(editable.length() - 1)) {
                    editable.delete(editable.length() - 1, editable.length());
                }
                if (editable.length() == 6 && Character.isDigit(editable.charAt(editable.length() - 1))) {
                    InputFilter[] filters = editable.getFilters();
                    editable.setFilters(new InputFilter[0]);
                    editable.insert(editable.length() - 1, String.valueOf(' '));
                    editable.setFilters(filters);
                }
                if (editable.length() < 10) {
                    PaymentReminderCreationActivity.this.vskcqLTQ.setText("");
                }
            }
            PaymentReminderCreationActivity.this.egwiL = false;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
