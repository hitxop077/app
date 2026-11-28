package net.one97.paytm.landingpage.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.CJRUserDefaultInfo;
import net.one97.paytm.common.entity.CJRUserInfoV2;
import net.one97.paytm.common.entity.wallet.VerifyProfileCardResponse;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p562sd.W7Cnq5;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FJRProfileVerifyBottomsheet extends W7Cnq5 implements View.OnClickListener {
    private static final String TAG = "FJRProfileVerifyBottomsheet";
    private String mEmail = null;
    private String mMobile = null;
    private CJRUserInfoV2 mUserInfo;

    private String getagreedDetails() {
        return RFQ3AA8.aXYSYCVY().oZ7qYn(getActivity(), "agreeddetails");
    }

    private void initViews(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_close);
        TextView textView = (TextView) view.findViewById(R.id.do_it_later);
        TextView textView2 = (TextView) view.findViewById(R.id.verify_mobile_text2);
        TextView textView3 = (TextView) view.findViewById(R.id.verify_email_text);
        TextView textView4 = (TextView) view.findViewById(R.id.verify_email_text2);
        TextView textView5 = (TextView) view.findViewById(R.id.email_edit);
        TextView textView6 = (TextView) view.findViewById(R.id.email_add);
        TextView textView7 = (TextView) view.findViewById(R.id.mobile_edit);
        TextView textView8 = (TextView) view.findViewById(R.id.bottomsheetbuttonconfirm);
        this.mMobile = LNd998w.fk0tr(getActivity().getApplicationContext());
        this.mEmail = LNd998w.bsO5Vo(getActivity().getApplicationContext());
        this.mUserInfo = new CJRUserInfoV2();
        CJRUserDefaultInfo cJRUserDefaultInfo = new CJRUserDefaultInfo();
        cJRUserDefaultInfo.setPhone(this.mMobile);
        cJRUserDefaultInfo.setEmail(this.mEmail);
        this.mUserInfo.setUserDefaultInfo(cJRUserDefaultInfo);
        this.mUserInfo.setUserId(LNd998w.gOqrBax(getActivity()));
        if (this.mMobile != null) {
            textView2.setText("+91 " + this.mMobile);
            textView2.setTextColor(getResources().getColor(R.color.color_222222));
        }
        if (this.mEmail != null) {
            textView3.setVisibility(0);
            textView4.setText(this.mEmail);
            textView4.setTextColor(getResources().getColor(R.color.color_222222));
        } else {
            textView6.setVisibility(0);
            textView5.setVisibility(8);
        }
        imageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView5.setOnClickListener(this);
        textView6.setOnClickListener(this);
        textView7.setOnClickListener(this);
        textView8.setOnClickListener(this);
    }

    public void callprofileemailadd() {
        Intent intentUTIfLNK0 = RFQ3AA8.eLbhX59K().uTIfLNK0(getActivity());
        intentUTIfLNK0.putExtra("email", this.mUserInfo.getUserDefaultInfo().getEmail());
        intentUTIfLNK0.putExtra("extra_home_data", this.mUserInfo);
        intentUTIfLNK0.putExtra(SFMiYa.MOBILE_EMAIL_FLAG, "email");
        intentUTIfLNK0.putExtra(SFMiYa.VERIFY_MOBILE_EMAIL, "emailadd");
        getActivity().startActivityForResult(intentUTIfLNK0, 211);
    }

    public void callprofileemailedit() {
        Intent intentUTIfLNK0 = RFQ3AA8.eLbhX59K().uTIfLNK0(getActivity());
        intentUTIfLNK0.putExtra("email", this.mEmail);
        intentUTIfLNK0.putExtra("extra_home_data", this.mUserInfo);
        intentUTIfLNK0.putExtra(SFMiYa.MOBILE_EMAIL_FLAG, "email");
        getActivity().startActivityForResult(intentUTIfLNK0, 211);
    }

    public void callprofilemobileedit() {
        Intent intentUTIfLNK0 = RFQ3AA8.eLbhX59K().uTIfLNK0(getActivity());
        intentUTIfLNK0.putExtra("mobileNumber", this.mMobile);
        intentUTIfLNK0.putExtra("extra_home_data", this.mUserInfo);
        intentUTIfLNK0.putExtra(SFMiYa.MOBILE_EMAIL_FLAG, "mobile");
        getActivity().startActivityForResult(intentUTIfLNK0, 211);
    }

    public void confirmApiCall() {
        String str = getagreedDetails();
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", LNd998w.gOqrBax(getActivity()));
        } catch (JSONException e10) {
            e10.getMessage();
        }
        HashMap map2 = new HashMap();
        map2.put("session_token", RFQ3AA8.eLbhX59K().getSSOToken(getActivity()));
        map2.put("Authorization", Lx1jI.m7KrVcu());
        String string = jSONObject.toString();
        if (LNd998w.dhljW(getActivity())) {
            RFQ3AA8.eszJ2B0a(getActivity(), str, new MY3jR(), map2, map, CJRCommonNetworkCall.MethodType.POST, string, new VerifyProfileCardResponse(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.iv_close) {
            dismiss();
            return;
        }
        if (id2 == R.id.do_it_later) {
            dismiss();
            return;
        }
        if (id2 == R.id.email_edit) {
            callprofileemailedit();
            return;
        }
        if (id2 == R.id.mobile_edit) {
            callprofilemobileedit();
            return;
        }
        if (id2 == R.id.email_add) {
            callprofileemailadd();
        } else if (id2 == R.id.bottomsheetbuttonconfirm) {
            confirmApiCall();
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.profile_verify_bottomsheet, viewGroup, false);
        initViews(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String str) {
        try {
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            uvR31TdRtsRj.ivfTYNl(this, str);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            net.one97.paytm.utils.UvR31Td.uTIfLNK0(FJRProfileVerifyBottomsheet.this.getActivity(), networkCustomError, FJRProfileVerifyBottomsheet.this.getActivity().getClass().getSimpleName(), null, false);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        }
    }
}
