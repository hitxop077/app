package com.paytmbank.contactDiscovery;

import Z1.RXa.UMYqOM;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.contactDiscovery.Jg4Z0Io9;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.p2pwrapper.CircularImageViewWrapper;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import p072c8.AjKBk;
import p072c8.CWlPQz9u;
import p072c8.MNBnd;
import p072c8.MTTopViewBean;
import p072c8.O0DWnU;
import p072c8.PxxW8Q1;
import p072c8.Qq2TyU2J;
import p072c8.SvaBAkIt;
import p072c8.UvR31Td;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Jg4Z0Io9 extends RecyclerView.GU39Hcg {
    public Boolean fdmP9GD;
    public ArrayList gmzPK;
    public b0 njNibPNp;
    public RFQ3AA8 vo5p9AUA;
    public boolean vskcqLTQ;
    public String xINpNt2d;
    public ArrayList zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final p072c8.VVpVRy njNibPNp;
        public final /* synthetic */ Jg4Z0Io9 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Jg4Z0Io9 jg4Z0Io9, p072c8.VVpVRy binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = jg4Z0Io9;
            this.njNibPNp = binding;
        }

        public final void n84TFkA9(SvaBAkIt contact) {
            Intrinsics.checkNotNullParameter(contact, "contact");
            this.njNibPNp.gmzPK.setText(contact.getTitle());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final View dNE3s;
        public final CircularImageViewWrapper fdmP9GD;
        public final AppCompatTextView gmzPK;
        public RelativeLayout i2VlO;
        public final RelativeLayout njNibPNp;
        public final AppCompatTextView pz7TsV;
        public final AppCompatTextView vo5p9AUA;
        public final TextView vskcqLTQ;
        public final AppCompatTextView xINpNt2d;
        public final AppCompatTextView zYD7SXW6;
        public final /* synthetic */ Jg4Z0Io9 zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Jg4Z0Io9 jg4Z0Io9, MNBnd binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.zigsCJW = jg4Z0Io9;
            RelativeLayout rlMainRow = binding.cOkM2;
            Intrinsics.checkNotNullExpressionValue(rlMainRow, "rlMainRow");
            this.njNibPNp = rlMainRow;
            AppCompatTextView contactItemInitials = binding.gmzPK;
            Intrinsics.checkNotNullExpressionValue(contactItemInitials, "contactItemInitials");
            this.vo5p9AUA = contactItemInitials;
            AppCompatTextView layerContactName = binding.ca3iT;
            Intrinsics.checkNotNullExpressionValue(layerContactName, "layerContactName");
            this.gmzPK = layerContactName;
            AppCompatTextView layerContactNumber = binding.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(layerContactNumber, "layerContactNumber");
            this.zYD7SXW6 = layerContactNumber;
            AppCompatTextView tvNewIcon = binding.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(tvNewIcon, "tvNewIcon");
            this.xINpNt2d = tvNewIcon;
            CircularImageViewWrapper p2pImgProfile = binding.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(p2pImgProfile, "p2pImgProfile");
            this.fdmP9GD = p2pImgProfile;
            TextView tvLastTxn = binding.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(tvLastTxn, "tvLastTxn");
            this.vskcqLTQ = tvLastTxn;
            AppCompatTextView tvInvite = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(tvInvite, "tvInvite");
            this.pz7TsV = tvInvite;
            View viewBottomDivider = binding.kEFka3;
            Intrinsics.checkNotNullExpressionValue(viewBottomDivider, "viewBottomDivider");
            this.dNE3s = viewBottomDivider;
            RelativeLayout rlSubtitle = binding.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(rlSubtitle, "rlSubtitle");
            this.i2VlO = rlSubtitle;
        }

        public static final void bsO5Vo(MY3jR mY3jR, ContactDetail contactDetail, Jg4Z0Io9 jg4Z0Io9, View view) {
            AjKBk ajKBk = AjKBk.eszJ2B0a;
            Context context = mY3jR.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            String strAXYSYCVY = ajKBk.aXYSYCVY((Activity) context, contactDetail.getPrimaryPhoneNumber());
            contactDetail.setEnteredMobileNo(Boolean.TRUE);
            if (strAXYSYCVY != null) {
                jg4Z0Io9.n84TFkA9().bbHLTg0(strAXYSYCVY, contactDetail.getContactName(), true, contactDetail, "ContactItemViewHolder");
            }
        }

        public final void c1pvtY(final ContactDetail item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.dNE3s;
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            PxxW8Q1.q1ORKN(view, !o5z56vt6.oZ7qYn(this.zigsCJW.rjljd6i(), i10));
            String primaryPhoneNumber = item.getPrimaryPhoneNumber();
            if (!TextUtils.isEmpty(item.getContactNewTime()) && TextUtils.isDigitsOnly(item.getContactNewTime())) {
                String contactNewTime = item.getContactNewTime();
                Intrinsics.checkNotNull(contactNewTime, "null cannot be cast to non-null type kotlin.String");
                if (Long.parseLong(contactNewTime) - System.currentTimeMillis() > 0) {
                    this.xINpNt2d.setVisibility(0);
                } else {
                    this.xINpNt2d.setVisibility(8);
                }
                n84TFkA9();
            } else if (TextUtils.isEmpty(item.getContactNewAddedTimeLocal()) || !TextUtils.isDigitsOnly(item.getContactNewAddedTimeLocal())) {
                this.xINpNt2d.setVisibility(8);
                TextView textView = this.vskcqLTQ;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = this.itemView.getContext().getString(CWlPQz9u.bank_contact_search_invite_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strELbhX59K = PxxW8Q1.eLbhX59K(item.getContactName());
                if (strELbhX59K == null) {
                    strELbhX59K = "";
                }
                String str = String.format(string, Arrays.copyOf(new Object[]{strELbhX59K}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                sMxPLer(item);
            } else {
                String contactNewAddedTimeLocal = item.getContactNewAddedTimeLocal();
                Intrinsics.checkNotNull(contactNewAddedTimeLocal, "null cannot be cast to non-null type kotlin.String");
                if (Long.parseLong(contactNewAddedTimeLocal) - System.currentTimeMillis() > 0) {
                    this.xINpNt2d.setVisibility(0);
                } else {
                    this.xINpNt2d.setVisibility(8);
                }
                n84TFkA9();
            }
            Jg4Z0Io9 jg4Z0Io9 = this.zigsCJW;
            AppCompatTextView appCompatTextView = this.gmzPK;
            String contactName = item.getContactName();
            jg4Z0Io9.rtsRj(appCompatTextView, contactName != null ? PxxW8Q1.eLbhX59K(contactName) : null);
            this.zigsCJW.q1ORKN(this.zYD7SXW6, item.getPrimaryPhoneNumber());
            this.zYD7SXW6.setText(primaryPhoneNumber != null ? o5z56vt6.ivfTYNl(primaryPhoneNumber) : null);
            if (TextUtils.isEmpty(item.getImageUrl())) {
                String localImageUrl = item.getLocalImageUrl();
                if (localImageUrl == null || localImageUrl.length() == 0) {
                    this.fdmP9GD.setVisibility(8);
                    this.vo5p9AUA.setVisibility(0);
                    String displayProfileHex = item.getDisplayProfileHex();
                    if (displayProfileHex != null && displayProfileHex.length() != 0) {
                        this.vo5p9AUA.setBackgroundColor(Color.parseColor(item.getDisplayProfileHex()));
                    }
                    String strAXYSYCVY = new Qq2TyU2J().aXYSYCVY(item.getContactName());
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String upperCase = strAXYSYCVY.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    this.vo5p9AUA.setText(upperCase);
                } else {
                    this.fdmP9GD.setVisibility(0);
                    this.vo5p9AUA.setVisibility(8);
                    com.bumptech.glide.Bv3FS bv3FSQLLw0g = com.bumptech.glide.RFQ3AA8.oyaOvpOs(this.itemView.getContext()).qLLw0g(item.getLocalImageUrl());
                    int i11 = O0DWnU.pb_scan_pay_default_profile;
                    Intrinsics.checkNotNull(((com.bumptech.glide.Bv3FS) ((com.bumptech.glide.Bv3FS) ((com.bumptech.glide.Bv3FS) bv3FSQLLw0g.cn2fu(i11)).mTWLV(i11)).zPJpxWz()).oZuW0(this.fdmP9GD));
                }
            } else {
                this.fdmP9GD.setVisibility(0);
                this.vo5p9AUA.setVisibility(8);
                com.bumptech.glide.Bv3FS bv3FSQLLw0g2 = com.bumptech.glide.RFQ3AA8.oyaOvpOs(this.itemView.getContext()).qLLw0g(item.getImageUrl());
                int i12 = O0DWnU.pb_scan_pay_default_profile;
                Intrinsics.checkNotNull(((com.bumptech.glide.Bv3FS) ((com.bumptech.glide.Bv3FS) ((com.bumptech.glide.Bv3FS) bv3FSQLLw0g2.cn2fu(i12)).mTWLV(i12)).zPJpxWz()).oZuW0(this.fdmP9GD));
            }
            RelativeLayout relativeLayout = this.njNibPNp;
            final Jg4Z0Io9 jg4Z0Io10 = this.zigsCJW;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: c8.KPH7ZX6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Jg4Z0Io9.MY3jR.bsO5Vo(this.njNibPNp, item, jg4Z0Io10, view2);
                }
            });
        }

        public final void n84TFkA9() {
            PxxW8Q1.q1ORKN(this.pz7TsV, false);
            PxxW8Q1.q1ORKN(this.vskcqLTQ, false);
            PxxW8Q1.q1ORKN(this.i2VlO, true);
        }

        public final void sMxPLer(ContactDetail contactDetail) {
            PxxW8Q1.dUI84(this.pz7TsV, !contactDetail.getIsPaytmUser() && Intrinsics.areEqual(this.zigsCJW.jAM6dcNA(), Boolean.TRUE));
            PxxW8Q1.dUI84(this.vskcqLTQ, !contactDetail.getIsPaytmUser() && Intrinsics.areEqual(this.zigsCJW.jAM6dcNA(), Boolean.TRUE));
            PxxW8Q1.q1ORKN(this.i2VlO, contactDetail.getIsPaytmUser() || Intrinsics.areEqual(this.zigsCJW.jAM6dcNA(), Boolean.TRUE));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void a(String str);

        void b(String str);
    }

    public Jg4Z0Io9(b0 viewModel, RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = viewModel;
        this.vo5p9AUA = rfq3aa8;
        this.gmzPK = new ArrayList();
        this.zYD7SXW6 = new ArrayList();
        this.xINpNt2d = "";
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        this.fdmP9GD = contactInterfaceAXYSYCVY != null ? Boolean.valueOf(contactInterfaceAXYSYCVY.getBooleanFromGTM("pbShowContactPageInviteTag_v2", false)) : null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        IJRDataModel iJRDataModel = (IJRDataModel) this.gmzPK.get(i10);
        if (iJRDataModel instanceof SvaBAkIt) {
            Object obj = this.gmzPK.get(i10);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.beans.GroupBean");
            return ((SvaBAkIt) obj).getGroupId();
        }
        if (!(iJRDataModel instanceof ContactDetail)) {
            return iJRDataModel instanceof CTABean ? 8 : -99;
        }
        Object obj2 = this.gmzPK.get(i10);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail");
        return ((ContactDetail) obj2).getContactType();
    }

    public final Boolean jAM6dcNA() {
        return this.fdmP9GD;
    }

    public final void mTWLV(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = rfq3aa8;
    }

    public final b0 n84TFkA9() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AAnYcst) {
            Object obj = this.gmzPK.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((AAnYcst) holder).n84TFkA9((SvaBAkIt) ((IJRDataModel) obj));
        } else if (holder instanceof MY3jR) {
            Object obj2 = this.gmzPK.get(i10);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail");
            ((MY3jR) holder).c1pvtY((ContactDetail) obj2, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 3 || i10 == 4) {
            p072c8.VVpVRy vVpVRyAXYSYCVY = p072c8.VVpVRy.aXYSYCVY(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(vVpVRyAXYSYCVY, "inflate(...)");
            return new AAnYcst(this, vVpVRyAXYSYCVY);
        }
        MNBnd mNBndAXYSYCVY = MNBnd.aXYSYCVY(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(mNBndAXYSYCVY, "inflate(...)");
        return new MY3jR(this, mNBndAXYSYCVY);
    }

    public final void q1ORKN(TextView view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (TextUtils.isEmpty(str)) {
            view.setVisibility(0);
            view.setText(str);
            return;
        }
        String str2 = this.xINpNt2d;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
        SpannableString spannableString = new SpannableString(str);
        for (String str3 : strArr) {
            Integer numValueOf = str != null ? Integer.valueOf(StringsKt.indexOf((CharSequence) str, str3, 0, true)) : null;
            if (!this.vskcqLTQ || TextUtils.isEmpty(str3) || numValueOf == null || numValueOf.intValue() == -1 || TextUtils.isEmpty(str)) {
                view.setVisibility(0);
                view.setText(spannableString);
            } else {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#00aced")), numValueOf.intValue(), numValueOf.intValue() + str3.length(), 33);
                view.setVisibility(0);
                view.setText(spannableString);
            }
        }
    }

    public final void qLLw0g(Context context, ArrayList arrayList, String str) {
        int size = arrayList.size();
        if (!arrayList.isEmpty() && (arrayList.get(0) instanceof MTTopViewBean)) {
            size--;
        }
        if (size > 0) {
            this.gmzPK.clear();
            this.gmzPK.addAll(arrayList);
            this.njNibPNp.lAA5v0F(false);
            b0.hk3cm(this.njNibPNp, "", 0, 2, null);
        } else if (!TextUtils.isEmpty(str) && (TextUtils.isDigitsOnly(str) || HicDZW.eszJ2B0a.eLbhX59K(str))) {
            this.gmzPK.clear();
            b0.hk3cm(this.njNibPNp, "", 0, 2, null);
            this.njNibPNp.fxjjp3L(true);
            this.njNibPNp.lAA5v0F(false);
        } else if (!TextUtils.isEmpty(str) && !StringsKt.contains$default((CharSequence) str, (CharSequence) " ", false, 2, (Object) null) && AjKBk.eszJ2B0a.osx7Pl0E(str)) {
            this.gmzPK.clear();
            b0.hk3cm(this.njNibPNp, "", 0, 2, null);
            this.njNibPNp.fxjjp3L(false);
            this.njNibPNp.fxjjp3L(true);
            this.njNibPNp.lAA5v0F(true);
        } else if (TextUtils.isEmpty(str) || TextUtils.isDigitsOnly(str) || HicDZW.eszJ2B0a.eLbhX59K(str)) {
            this.gmzPK.clear();
            this.gmzPK.addAll(this.zYD7SXW6);
            b0.hk3cm(this.njNibPNp, "", 0, 2, null);
            this.njNibPNp.fxjjp3L(false);
            this.njNibPNp.lAA5v0F(false);
        } else {
            if (VX4rr.eLbhX59K(context)) {
                b0 b0Var = this.njNibPNp;
                String string = context.getString(CWlPQz9u.bank_contact_search_no_string_founds, str);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                b0Var.t6NhO2(string, UvR31Td.color_00b8f5);
            }
            this.gmzPK.clear();
            this.gmzPK.addAll(arrayList);
            this.njNibPNp.fxjjp3L(false);
            this.njNibPNp.lAA5v0F(false);
        }
        notifyDataSetChanged();
    }

    public final void rJCQt16(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.zYD7SXW6.clear();
        this.gmzPK.clear();
        this.zYD7SXW6.addAll(list);
        this.gmzPK.addAll(list);
        notifyDataSetChanged();
    }

    public final ArrayList rjljd6i() {
        return this.gmzPK;
    }

    public final void rtsRj(TextView view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (TextUtils.isEmpty(str)) {
            view.setVisibility(0);
            view.setText(str);
            return;
        }
        String str2 = this.xINpNt2d;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
        SpannableString spannableString = new SpannableString(str);
        for (String str3 : strArr) {
            Integer numValueOf = str != null ? Integer.valueOf(StringsKt.indexOf((CharSequence) str, str3, 0, true)) : null;
            if (!this.vskcqLTQ || TextUtils.isEmpty(str3) || numValueOf == null || numValueOf.intValue() == -1 || TextUtils.isEmpty(str)) {
                view.setVisibility(0);
                view.setText(spannableString);
            } else {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#00aced")), numValueOf.intValue(), numValueOf.intValue() + str3.length(), 33);
                view.setVisibility(0);
                view.setText(spannableString);
            }
        }
    }

    public final void uTIfLNK0(b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "<set-?>");
        this.njNibPNp = b0Var;
    }

    public final void zPJpxWz(Context mContext, String query) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(query, "query");
        this.gmzPK.clear();
        this.gmzPK.addAll(this.zYD7SXW6);
        if (TextUtils.isEmpty(query)) {
            notifyDataSetChanged();
        } else {
            oyaOvpOs(mContext, query);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ec  */
    public final boolean oyaOvpOs(Context mContext, String q10) {
        String str;
        int i10;
        Iterator it2;
        boolean z10;
        Object obj;
        int i11;
        String primaryPhoneNumber;
        String contactNickName;
        String contactName;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(q10, "q");
        this.xINpNt2d = q10;
        this.vskcqLTQ = !TextUtils.isEmpty(q10);
        ArrayList arrayList = new ArrayList();
        if (this.xINpNt2d.length() > 0) {
            String str2 = this.xINpNt2d;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str2.toLowerCase(locale);
            String str3 = UMYqOM.jHFjBzwxtZkgcB;
            Intrinsics.checkNotNullExpressionValue(lowerCase, str3);
            List listSplit$default = StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null);
            int i12 = 0;
            String[] strArr = (String[]) listSplit$default.toArray(new String[0]);
            Iterator it3 = this.zYD7SXW6.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            int size = -99;
            while (it3.hasNext()) {
                Object next = it3.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                IJRDataModel iJRDataModel = (IJRDataModel) next;
                int length = strArr.length;
                int i13 = i12;
                int i14 = i13;
                while (i13 < length) {
                    String str4 = strArr[i13];
                    if (iJRDataModel instanceof ContactDetail) {
                        ContactDetail contactDetail = (ContactDetail) iJRDataModel;
                        if (contactDetail.getContactType() == O5Z56VT6.AAnYcst.PHONEBOOK.b()) {
                            if (TextUtils.isEmpty(contactDetail.getContactName()) || (contactName = contactDetail.getContactName()) == null) {
                                it2 = it3;
                                if (!TextUtils.isEmpty(contactDetail.getContactNickName()) || (contactNickName = contactDetail.getContactNickName()) == null) {
                                    z10 = true;
                                    obj = null;
                                    i11 = 2;
                                } else {
                                    Locale locale2 = Locale.getDefault();
                                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                                    String lowerCase2 = contactNickName.toLowerCase(locale2);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, str3);
                                    if (lowerCase2 != null) {
                                        obj = null;
                                        i11 = 2;
                                        z10 = true;
                                        if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) str4, false, 2, (Object) null)) {
                                        }
                                        i14++;
                                    } else {
                                        z10 = true;
                                        obj = null;
                                        i11 = 2;
                                    }
                                }
                                primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                                str = str3;
                                i10 = 0;
                                if (primaryPhoneNumber == null && StringsKt.contains$default((CharSequence) primaryPhoneNumber, (CharSequence) str4, false, i11, obj) == z10) {
                                    i14++;
                                }
                            } else {
                                Locale locale3 = Locale.getDefault();
                                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                                String lowerCase3 = contactName.toLowerCase(locale3);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, str3);
                                if (lowerCase3 != null) {
                                    it2 = it3;
                                    if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str4, false, 2, (Object) null)) {
                                    }
                                } else {
                                    it2 = it3;
                                }
                                if (TextUtils.isEmpty(contactDetail.getContactNickName())) {
                                    z10 = true;
                                    obj = null;
                                    i11 = 2;
                                } else {
                                    z10 = true;
                                    obj = null;
                                    i11 = 2;
                                }
                                primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                                str = str3;
                                i10 = 0;
                                if (primaryPhoneNumber == null) {
                                }
                            }
                            str = str3;
                            i10 = 0;
                            i14++;
                        } else {
                            str = str3;
                            it2 = it3;
                            i10 = 0;
                        }
                    } else {
                        str = str3;
                        i10 = i12;
                        it2 = it3;
                    }
                    i13++;
                    i12 = i10;
                    str3 = str;
                    it3 = it2;
                }
                String str5 = str3;
                int i15 = i12;
                Iterator it4 = it3;
                if (iJRDataModel instanceof MTTopViewBean) {
                    arrayList.add(iJRDataModel);
                }
                if (i14 == strArr.length) {
                    if (size == -99) {
                        size = arrayList.size();
                    }
                    arrayList.add(iJRDataModel);
                }
                i12 = i15;
                str3 = str5;
                it3 = it4;
            }
            if (size != -99) {
                SvaBAkIt svaBAkIt = new SvaBAkIt();
                svaBAkIt.a(mContext.getString(CWlPQz9u.bank_contact_scan_contacts_header_searching));
                svaBAkIt.a(3);
                arrayList.add(size, svaBAkIt);
            }
        } else {
            this.gmzPK.clear();
            this.gmzPK.addAll(this.zYD7SXW6);
        }
        qLLw0g(mContext, arrayList, this.xINpNt2d);
        if (this.gmzPK.isEmpty()) {
            RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            if (rfq3aa8 == null) {
                return true;
            }
            rfq3aa8.a("Adapter2");
            return true;
        }
        RFQ3AA8 rfq3aa9 = this.vo5p9AUA;
        if (rfq3aa9 == null) {
            return true;
        }
        rfq3aa9.b("Adapter2");
        return true;
    }
}
