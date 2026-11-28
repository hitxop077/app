package com.paytmbank.contactDiscovery;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.contactDiscovery.JQAVH;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p072c8.CWlPQz9u;
import p072c8.O0DWnU;
import p072c8.PxxW8Q1;
import p072c8.QLaNltKD;
import p072c8.Qq2TyU2J;
import p072c8.UvR31Td;
import p072c8.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH extends RecyclerView.GU39Hcg {
    public final int dNE3s;
    public boolean fdmP9GD;
    public MY3jR gmzPK;
    public Context njNibPNp;
    public List pz7TsV;
    public List vo5p9AUA;
    public ArrayList vskcqLTQ;
    public String xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ JQAVH bBHqyf;
        public final View ca3iT;
        public final ConstraintLayout dNE3s;
        public final TextView fdmP9GD;
        public final ImageView gmzPK;
        public final RelativeLayout i2VlO;
        public final ImageView njNibPNp;
        public final TextView pz7TsV;
        public final TextView vo5p9AUA;
        public final TextView vskcqLTQ;
        public final TextView xINpNt2d;
        public final TextView zYD7SXW6;
        public final RelativeLayout zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JQAVH jqavh, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.bBHqyf = jqavh;
            View viewFindViewById = view.findViewById(QLaNltKD.ivPayProfile);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(QLaNltKD.tvPayName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(QLaNltKD.ivPayProfileList);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (ImageView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(QLaNltKD.layer_contact_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(QLaNltKD.tv_Contact_list);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(QLaNltKD.contact_item_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(QLaNltKD.payAgain_item_initials);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(QLaNltKD.tv_last_txn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.pz7TsV = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(QLaNltKD.rvLayoutGrid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.dNE3s = (ConstraintLayout) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(QLaNltKD.rvLayoutList);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.i2VlO = (RelativeLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(QLaNltKD.contact_item_logo_rl);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.zigsCJW = (RelativeLayout) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(QLaNltKD.viewBottomDivider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.ca3iT = viewFindViewById12;
        }

        public final TextView bsO5Vo() {
            return this.vskcqLTQ;
        }

        public final TextView c1pvtY() {
            return this.xINpNt2d;
        }

        public final TextView eImdmIyv() {
            return this.pz7TsV;
        }

        public final ImageView eTQUrp() {
            return this.njNibPNp;
        }

        public final RelativeLayout fk0tr() {
            return this.i2VlO;
        }

        public final ConstraintLayout jdF33N() {
            return this.dNE3s;
        }

        public final TextView mK94T() {
            return this.zYD7SXW6;
        }

        public final TextView n84TFkA9() {
            return this.fdmP9GD;
        }

        public final ImageView nyeBEo() {
            return this.gmzPK;
        }

        public final RelativeLayout sMxPLer() {
            return this.zigsCJW;
        }

        public final TextView wtGiK9b() {
            return this.vo5p9AUA;
        }

        public final View z3luKc() {
            return this.ca3iT;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a();

        void a(String str);

        void b(String str);

        void gGesuy64(int i10, p072c8.XbU7b xbU7b);
    }

    public JQAVH(Context context, List gridItems, MY3jR mY3jR, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gridItems, "gridItems");
        this.njNibPNp = context;
        this.vo5p9AUA = gridItems;
        this.gmzPK = mY3jR;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = "";
        this.vskcqLTQ = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.pz7TsV = arrayList;
        arrayList.addAll(this.vo5p9AUA);
        this.vskcqLTQ.addAll(this.vo5p9AUA);
        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
        this.dNE3s = contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getIntegerFromGTM("pb_max_recent_countV2", 16) : 16;
    }

    public static final void qLLw0g(JQAVH jqavh, int i10, p072c8.XbU7b xbU7b, View view) {
        if (jqavh.zYD7SXW6 || i10 != jqavh.dNE3s - 1 || jqavh.vo5p9AUA.size() <= jqavh.dNE3s) {
            MY3jR mY3jR = jqavh.gmzPK;
            if (mY3jR != null) {
                mY3jR.gGesuy64(i10, xbU7b);
                return;
            }
            return;
        }
        MY3jR mY3jR2 = jqavh.gmzPK;
        if (mY3jR2 != null) {
            mY3jR2.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.zYD7SXW6 ? this.vo5p9AUA.size() : Math.min(this.dNE3s, this.vo5p9AUA.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.njNibPNp).inflate(YcaGN.item_pay_again, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new AAnYcst(this, viewInflate);
    }

    public final void q1ORKN(String query, List originalList) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(originalList, "originalList");
        this.xINpNt2d = query;
        this.fdmP9GD = true;
        this.vskcqLTQ.clear();
        List listAXYSYCVY = HicDZW.eszJ2B0a.aXYSYCVY(originalList);
        if (query.length() > 0) {
            ArrayList arrayList = this.vskcqLTQ;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listAXYSYCVY) {
                p072c8.XbU7b xbU7b = (p072c8.XbU7b) obj;
                if (StringsKt.contains((CharSequence) xbU7b.ivfTYNl(), (CharSequence) query, true) || StringsKt.contains((CharSequence) xbU7b.zDWsfFRp(), (CharSequence) query, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
        } else {
            this.vskcqLTQ.addAll(listAXYSYCVY);
        }
        CollectionsKt.toMutableList((Collection) this.vskcqLTQ);
        notifyDataSetChanged();
        if (this.vskcqLTQ.isEmpty()) {
            MY3jR mY3jR = this.gmzPK;
            if (mY3jR != null) {
                mY3jR.a("Adapter1");
                return;
            }
            return;
        }
        MY3jR mY3jR2 = this.gmzPK;
        if (mY3jR2 != null) {
            mY3jR2.b("Adapter1");
        }
    }

    public final CharSequence rjljd6i(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableString spannableString = new SpannableString(text);
        String str = this.xINpNt2d;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = text.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase2, lowerCase, 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#00aced")), iIndexOf$default, lowerCase.length() + iIndexOf$default, 33);
        }
        return spannableString;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final p072c8.XbU7b xbU7b = (p072c8.XbU7b) this.vo5p9AUA.get(i10);
        if (this.zYD7SXW6 || i10 != this.dNE3s - 1 || this.vo5p9AUA.size() <= this.dNE3s) {
            p072c8.XbU7b xbU7b2 = (p072c8.XbU7b) this.vo5p9AUA.get(i10);
            CharSequence charSequenceRjljd6i = rjljd6i(xbU7b2.ivfTYNl());
            String strIvfTYNl = xbU7b2.ivfTYNl();
            if (strIvfTYNl == null || strIvfTYNl.length() == 0) {
                PxxW8Q1.osx7Pl0E(holder.mK94T());
                PxxW8Q1.oZ7qYn(holder.wtGiK9b(), false, 1, null);
                holder.wtGiK9b().setText(xbU7b2.zDWsfFRp());
                String strELbhX59K = xbU7b2.eLbhX59K();
                if (strELbhX59K == null || strELbhX59K.length() == 0) {
                    PxxW8Q1.osx7Pl0E(holder.eTQUrp());
                    PxxW8Q1.osx7Pl0E(holder.nyeBEo());
                    TextView textViewN84TFkA9 = holder.n84TFkA9();
                    int i11 = O0DWnU.pb_ic_profile_new;
                    textViewN84TFkA9.setBackgroundResource(i11);
                    holder.bsO5Vo().setBackgroundResource(i11);
                } else {
                    PxxW8Q1.oZ7qYn(holder.eTQUrp(), false, 1, null);
                    PxxW8Q1.oZ7qYn(holder.nyeBEo(), false, 1, null);
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    o5z56vt6.dUI84(xbU7b2.eLbhX59K(), this.njNibPNp, holder.eTQUrp());
                    o5z56vt6.dUI84(xbU7b2.eLbhX59K(), this.njNibPNp, holder.nyeBEo());
                }
            } else {
                PxxW8Q1.oZ7qYn(holder.mK94T(), false, 1, null);
                PxxW8Q1.oZ7qYn(holder.wtGiK9b(), false, 1, null);
                holder.wtGiK9b().setText(xbU7b2.ivfTYNl());
                String strELbhX59K2 = xbU7b2.eLbhX59K();
                if (strELbhX59K2 != null && strELbhX59K2.length() != 0) {
                    PxxW8Q1.oZ7qYn(holder.eTQUrp(), false, 1, null);
                    PxxW8Q1.oZ7qYn(holder.nyeBEo(), false, 1, null);
                    O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                    o5z56vt7.dUI84(xbU7b2.eLbhX59K(), this.njNibPNp, holder.eTQUrp());
                    o5z56vt7.dUI84(xbU7b2.eLbhX59K(), this.njNibPNp, holder.nyeBEo());
                    PxxW8Q1.osx7Pl0E(holder.mK94T());
                    PxxW8Q1.osx7Pl0E(holder.wtGiK9b());
                } else if (Intrinsics.areEqual(xbU7b2.ivfTYNl(), xbU7b2.zDWsfFRp())) {
                    PxxW8Q1.osx7Pl0E(holder.eTQUrp());
                    PxxW8Q1.osx7Pl0E(holder.nyeBEo());
                    PxxW8Q1.oZ7qYn(holder.mK94T(), false, 1, null);
                    PxxW8Q1.oZ7qYn(holder.wtGiK9b(), false, 1, null);
                    holder.mK94T().setText(charSequenceRjljd6i);
                    holder.wtGiK9b().setText(charSequenceRjljd6i);
                    TextView textViewN84TFkA10 = holder.n84TFkA9();
                    int i12 = O0DWnU.pb_ic_profile_new;
                    textViewN84TFkA10.setBackgroundResource(i12);
                    holder.bsO5Vo().setBackgroundResource(i12);
                } else {
                    PxxW8Q1.osx7Pl0E(holder.eTQUrp());
                    PxxW8Q1.osx7Pl0E(holder.nyeBEo());
                    String strAXYSYCVY = new Qq2TyU2J().aXYSYCVY(xbU7b2.ivfTYNl());
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String upperCase = strAXYSYCVY.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    holder.bsO5Vo().setText(upperCase);
                    holder.n84TFkA9().setText(upperCase);
                    VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
                    String string = (String) vVpVRy.mK94T().get(((p072c8.XbU7b) this.vo5p9AUA.get(i10)).zDWsfFRp());
                    if (string == null || string.length() == 0) {
                        Object objIvfTYNl = vVpVRy.ivfTYNl(((p072c8.XbU7b) this.vo5p9AUA.get(i10)).ivfTYNl());
                        if (objIvfTYNl == null) {
                            objIvfTYNl = "#56CCDE";
                        }
                        string = objIvfTYNl.toString();
                    }
                    int color = Color.parseColor(string);
                    holder.n84TFkA9().setBackgroundColor(color);
                    holder.bsO5Vo().setBackgroundColor(color);
                    PxxW8Q1.oZ7qYn(holder.mK94T(), false, 1, null);
                    PxxW8Q1.oZ7qYn(holder.wtGiK9b(), false, 1, null);
                    holder.mK94T().setText(charSequenceRjljd6i);
                    holder.wtGiK9b().setText(charSequenceRjljd6i);
                }
            }
            CharSequence charSequenceRjljd6i2 = rjljd6i(xbU7b2.zDWsfFRp());
            holder.c1pvtY().setText(charSequenceRjljd6i2 != null ? O5Z56VT6.eszJ2B0a.ivfTYNl(charSequenceRjljd6i2.toString()) : null);
        } else {
            holder.wtGiK9b().setText(this.njNibPNp.getString(CWlPQz9u.bank_contact_see_all));
            holder.wtGiK9b().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.njNibPNp, UvR31Td.color_00B8F5));
            holder.eTQUrp().setImageResource(O0DWnU.pb_see_all_right_arrow);
            PxxW8Q1.oZ7qYn(holder.eTQUrp(), false, 1, null);
            PxxW8Q1.oZ7qYn(holder.jdF33N(), false, 1, null);
            PxxW8Q1.osx7Pl0E(holder.sMxPLer());
        }
        if (this.zYD7SXW6) {
            PxxW8Q1.oZ7qYn(holder.fk0tr(), false, 1, null);
            PxxW8Q1.osx7Pl0E(holder.jdF33N());
        } else {
            PxxW8Q1.oZ7qYn(holder.jdF33N(), false, 1, null);
            PxxW8Q1.osx7Pl0E(holder.fk0tr());
        }
        if (i10 == getItemCount() - 1) {
            PxxW8Q1.osx7Pl0E(holder.z3luKc());
        } else {
            PxxW8Q1.oZ7qYn(holder.z3luKc(), false, 1, null);
        }
        p072c8.XbU7b xbU7b3 = (p072c8.XbU7b) this.vo5p9AUA.get(i10);
        TextView textViewEImdmIyv = holder.eImdmIyv();
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J();
        String strOsx7Pl0E = xbU7b3.osx7Pl0E();
        if (strOsx7Pl0E == null) {
            strOsx7Pl0E = String.valueOf(System.currentTimeMillis());
        }
        String strEszJ2B0a = xbU7b3.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        Context context = holder.eImdmIyv().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textViewEImdmIyv.setText(qq2TyU2J.eLbhX59K(strOsx7Pl0E, strEszJ2B0a, context));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: c8.Wg91SLQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.qLLw0g(this.njNibPNp, i10, xbU7b, view);
            }
        });
    }

    public final ArrayList zPJpxWz() {
        return this.vskcqLTQ;
    }
}
