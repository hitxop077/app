package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.B7egvu;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AlertController {
    public int aNB31q;
    public final VI3TfJlk aXYSYCVY;
    public Drawable bsO5Vo;
    public CharSequence c1pvtY;
    public int d3penA;
    public ListView dUI84;
    public Message eImdmIyv;
    public final Window eLbhX59K;
    public NestedScrollView eTQUrp;
    public ListAdapter egsKh;
    public final Context eszJ2B0a;
    public int f4bPf;
    public boolean fIz14cTt;
    public TextView fk0tr;
    public TextView gA0EO;
    public CharSequence ivfTYNl;
    public Drawable jAM6dcNA;
    public ImageView jdF33N;
    public Handler m7KrVcu;
    public Drawable mK94T;
    public CharSequence mTWLV;
    public int myMyVU;
    public Message n84TFkA9;
    public View oZ7qYn;
    public CharSequence osx7Pl0E;
    public CharSequence oyaOvpOs;
    public int q1ORKN;
    public int qLLw0g;
    public Message rJCQt16;
    public int rjljd6i;
    public Button rtsRj;
    public Button sMxPLer;
    public int sgXstV;
    public int uTIfLNK0;
    public Drawable wtGiK9b;
    public int ydGaB1bU;
    public Button yxejkub;
    public View z3luKc;
    public final int zDWsfFRp;
    public int zPJpxWz;
    public boolean uYRSwDm = false;
    public int nyeBEo = 0;
    public int ceTXybVl = -1;
    public int sVizei = 0;
    public final View.OnClickListener rrOpSI = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final LayoutInflater aXYSYCVY;
        public CharSequence[] bsO5Vo;
        public DialogInterface.OnClickListener c1pvtY;
        public DialogInterface.OnMultiChoiceClickListener d3penA;
        public View dUI84;
        public int eImdmIyv;
        public int eTQUrp;
        public boolean egsKh;
        public final Context eszJ2B0a;
        public Cursor f4bPf;
        public boolean[] fk0tr;
        public int jdF33N;
        public View mK94T;
        public Drawable mTWLV;
        public String myMyVU;
        public DialogInterface.OnKeyListener n84TFkA9;
        public int nyeBEo;
        public CharSequence oZ7qYn;
        public CharSequence osx7Pl0E;
        public DialogInterface.OnDismissListener oyaOvpOs;
        public CharSequence q1ORKN;
        public DialogInterface.OnClickListener qLLw0g;
        public DialogInterface.OnClickListener rJCQt16;
        public CharSequence rjljd6i;
        public DialogInterface.OnCancelListener rtsRj;
        public ListAdapter sMxPLer;
        public String sgXstV;
        public Drawable uTIfLNK0;
        public DialogInterface.OnClickListener uYRSwDm;
        public int wtGiK9b;
        public AdapterView.OnItemSelectedListener ydGaB1bU;
        public CharSequence yxejkub;
        public boolean z3luKc;
        public Drawable zDWsfFRp;
        public Drawable zPJpxWz;
        public int eLbhX59K = 0;
        public int ivfTYNl = 0;
        public boolean gA0EO = false;
        public int ceTXybVl = -1;
        public boolean aNB31q = true;
        public boolean jAM6dcNA = true;

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0286AAnYcst extends CursorAdapter {
            public final /* synthetic */ RecycleListView gmzPK;
            public final int njNibPNp;
            public final int vo5p9AUA;
            public final /* synthetic */ AlertController zYD7SXW6;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0286AAnYcst(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.gmzPK = recycleListView;
                this.zYD7SXW6 = alertController;
                Cursor cursor2 = getCursor();
                this.njNibPNp = cursor2.getColumnIndexOrThrow(AAnYcst.this.myMyVU);
                this.vo5p9AUA = cursor2.getColumnIndexOrThrow(AAnYcst.this.sgXstV);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.njNibPNp));
                this.gmzPK.setItemChecked(cursor.getPosition(), cursor.getInt(this.vo5p9AUA) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return AAnYcst.this.aXYSYCVY.inflate(this.zYD7SXW6.sgXstV, viewGroup, false);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements AdapterView.OnItemClickListener {
            public final /* synthetic */ RecycleListView njNibPNp;
            public final /* synthetic */ AlertController vo5p9AUA;

            public LNd998w(RecycleListView recycleListView, AlertController alertController) {
                this.njNibPNp = recycleListView;
                this.vo5p9AUA = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = AAnYcst.this.fk0tr;
                if (zArr != null) {
                    zArr[i10] = this.njNibPNp.isItemChecked(i10);
                }
                AAnYcst.this.d3penA.onClick(this.vo5p9AUA.aXYSYCVY, i10, this.njNibPNp.isItemChecked(i10));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends ArrayAdapter {
            public final /* synthetic */ RecycleListView njNibPNp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.njNibPNp = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = AAnYcst.this.fk0tr;
                if (zArr != null && zArr[i10]) {
                    this.njNibPNp.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements AdapterView.OnItemClickListener {
            public final /* synthetic */ AlertController njNibPNp;

            public RFQ3AA8(AlertController alertController) {
                this.njNibPNp = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                AAnYcst.this.c1pvtY.onClick(this.njNibPNp.aXYSYCVY, i10);
                if (AAnYcst.this.egsKh) {
                    return;
                }
                this.njNibPNp.aXYSYCVY.dismiss();
            }
        }

        public AAnYcst(Context context) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public final void aXYSYCVY(AlertController alertController) {
            AAnYcst aAnYcst;
            AlertController alertController2;
            ListAdapter lNd998w;
            RecycleListView recycleListView = (RecycleListView) this.aXYSYCVY.inflate(alertController.myMyVU, (ViewGroup) null);
            if (!this.z3luKc) {
                aAnYcst = this;
                alertController2 = alertController;
                int i10 = aAnYcst.egsKh ? alertController2.ydGaB1bU : alertController2.aNB31q;
                if (aAnYcst.f4bPf != null) {
                    lNd998w = new SimpleCursorAdapter(aAnYcst.eszJ2B0a, i10, aAnYcst.f4bPf, new String[]{aAnYcst.myMyVU}, new int[]{R.id.text1});
                } else {
                    lNd998w = aAnYcst.sMxPLer;
                    if (lNd998w == null) {
                        lNd998w = new LNd998w(aAnYcst.eszJ2B0a, i10, R.id.text1, aAnYcst.bsO5Vo);
                    }
                }
            } else if (this.f4bPf == null) {
                aAnYcst = this;
                lNd998w = aAnYcst.new MY3jR(this.eszJ2B0a, alertController.sgXstV, R.id.text1, this.bsO5Vo, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                aAnYcst = this;
                alertController2 = alertController;
                lNd998w = aAnYcst.new C0286AAnYcst(aAnYcst.eszJ2B0a, aAnYcst.f4bPf, false, recycleListView, alertController2);
            }
            alertController2.egsKh = lNd998w;
            alertController2.ceTXybVl = aAnYcst.ceTXybVl;
            if (aAnYcst.c1pvtY != null) {
                recycleListView.setOnItemClickListener(new RFQ3AA8(alertController2));
            } else if (aAnYcst.d3penA != null) {
                recycleListView.setOnItemClickListener(new LNd998w(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = aAnYcst.ydGaB1bU;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (aAnYcst.egsKh) {
                recycleListView.setChoiceMode(1);
            } else if (aAnYcst.z3luKc) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.dUI84 = recycleListView;
        }

        public void eszJ2B0a(AlertController alertController) {
            AlertController alertController2;
            View view = this.dUI84;
            if (view != null) {
                alertController.q1ORKN(view);
            } else {
                CharSequence charSequence = this.osx7Pl0E;
                if (charSequence != null) {
                    alertController.rJCQt16(charSequence);
                }
                Drawable drawable = this.zDWsfFRp;
                if (drawable != null) {
                    alertController.uYRSwDm(drawable);
                }
                int i10 = this.eLbhX59K;
                if (i10 != 0) {
                    alertController.uTIfLNK0(i10);
                }
                int i11 = this.ivfTYNl;
                if (i11 != 0) {
                    alertController.uTIfLNK0(alertController.zDWsfFRp(i11));
                }
            }
            CharSequence charSequence2 = this.oZ7qYn;
            if (charSequence2 != null) {
                alertController.yxejkub(charSequence2);
            }
            CharSequence charSequence3 = this.rjljd6i;
            if (charSequence3 == null && this.zPJpxWz == null) {
                alertController2 = alertController;
            } else {
                alertController.qLLw0g(-1, charSequence3, this.qLLw0g, null, this.zPJpxWz);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.q1ORKN;
            if (charSequence4 != null || this.uTIfLNK0 != null) {
                alertController2.qLLw0g(-2, charSequence4, this.uYRSwDm, null, this.uTIfLNK0);
            }
            CharSequence charSequence5 = this.yxejkub;
            if (charSequence5 != null || this.mTWLV != null) {
                alertController2.qLLw0g(-3, charSequence5, this.rJCQt16, null, this.mTWLV);
            }
            if (this.bsO5Vo != null || this.f4bPf != null || this.sMxPLer != null) {
                aXYSYCVY(alertController2);
            }
            View view2 = this.mK94T;
            if (view2 != null) {
                if (this.gA0EO) {
                    alertController2.oyaOvpOs(view2, this.eTQUrp, this.nyeBEo, this.wtGiK9b, this.jdF33N);
                    return;
                } else {
                    alertController2.rtsRj(view2);
                    return;
                }
            }
            int i12 = this.eImdmIyv;
            if (i12 != 0) {
                alertController2.jAM6dcNA(i12);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends ArrayAdapter {
        public LNd998w(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.yxejkub && (message3 = alertController.rJCQt16) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.rtsRj || (message2 = alertController.n84TFkA9) == null) {
                messageObtain = (view != alertController.sMxPLer || (message = alertController.eImdmIyv) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.m7KrVcu.obtainMessage(1, alertController2.aXYSYCVY).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Handler {
        public WeakReference eszJ2B0a;

        public RFQ3AA8(DialogInterface dialogInterface) {
            this.eszJ2B0a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.eszJ2B0a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RecycleListView extends ListView {
        public final int njNibPNp;
        public final int vo5p9AUA;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public void setHasDecor(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.njNibPNp, getPaddingRight(), z11 ? getPaddingBottom() : this.vo5p9AUA);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, phbrmr.JQAVH.RecycleListView);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getDimensionPixelOffset(phbrmr.JQAVH.RecycleListView_paddingBottomNoButtons, -1);
            this.njNibPNp = typedArrayObtainStyledAttributes.getDimensionPixelOffset(phbrmr.JQAVH.RecycleListView_paddingTopNoTitle, -1);
        }
    }

    public AlertController(Context context, VI3TfJlk vI3TfJlk, Window window) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = vI3TfJlk;
        this.eLbhX59K = window;
        this.m7KrVcu = new RFQ3AA8(vI3TfJlk);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, phbrmr.JQAVH.AlertDialog, phbrmr.MY3jR.alertDialogStyle, 0);
        this.d3penA = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AlertDialog_android_layout, 0);
        this.f4bPf = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AlertDialog_buttonPanelSideLayout, 0);
        this.myMyVU = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AlertDialog_listLayout, 0);
        this.sgXstV = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AlertDialog_multiChoiceItemLayout, 0);
        this.ydGaB1bU = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AlertDialog_singleChoiceItemLayout, 0);
        this.aNB31q = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AlertDialog_listItemLayout, 0);
        this.fIz14cTt = typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.AlertDialog_showTitle, true);
        this.zDWsfFRp = typedArrayObtainStyledAttributes.getDimensionPixelSize(phbrmr.JQAVH.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        vI3TfJlk.supportRequestWindowFeature(1);
    }

    public static boolean eszJ2B0a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (eszJ2B0a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static boolean mK94T(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(phbrmr.MY3jR.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    public final void aXYSYCVY(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public final void bsO5Vo(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.eLbhX59K.findViewById(phbrmr.XbU7b.scrollView);
        this.eTQUrp = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.eTQUrp.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.fk0tr = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.osx7Pl0E;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.eTQUrp.removeView(this.fk0tr);
        if (this.dUI84 == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.eTQUrp.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.eTQUrp);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.dUI84, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void c1pvtY(ViewGroup viewGroup) {
        if (this.z3luKc != null) {
            viewGroup.addView(this.z3luKc, 0, new ViewGroup.LayoutParams(-1, -2));
            this.eLbhX59K.findViewById(phbrmr.XbU7b.title_template).setVisibility(8);
            return;
        }
        this.jdF33N = (ImageView) this.eLbhX59K.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.ivfTYNl) || !this.fIz14cTt) {
            this.eLbhX59K.findViewById(phbrmr.XbU7b.title_template).setVisibility(8);
            this.jdF33N.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.eLbhX59K.findViewById(phbrmr.XbU7b.alertTitle);
        this.gA0EO = textView;
        textView.setText(this.ivfTYNl);
        int i10 = this.nyeBEo;
        if (i10 != 0) {
            this.jdF33N.setImageResource(i10);
            return;
        }
        Drawable drawable = this.wtGiK9b;
        if (drawable != null) {
            this.jdF33N.setImageDrawable(drawable);
        } else {
            this.gA0EO.setPadding(this.jdF33N.getPaddingLeft(), this.jdF33N.getPaddingTop(), this.jdF33N.getPaddingRight(), this.jdF33N.getPaddingBottom());
            this.jdF33N.setVisibility(8);
        }
    }

    public boolean dUI84(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.eTQUrp;
        return nestedScrollView != null && nestedScrollView.uYRSwDm(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eImdmIyv() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.eLbhX59K.findViewById(phbrmr.XbU7b.parentPanel);
        int i10 = phbrmr.XbU7b.topPanel;
        View viewFindViewById4 = viewFindViewById3.findViewById(i10);
        int i11 = phbrmr.XbU7b.contentPanel;
        View viewFindViewById5 = viewFindViewById3.findViewById(i11);
        int i12 = phbrmr.XbU7b.buttonPanel;
        View viewFindViewById6 = viewFindViewById3.findViewById(i12);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(phbrmr.XbU7b.customPanel);
        sMxPLer(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(i10);
        View viewFindViewById8 = viewGroup.findViewById(i11);
        View viewFindViewById9 = viewGroup.findViewById(i12);
        ViewGroup viewGroupRjljd6i = rjljd6i(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupRjljd6i2 = rjljd6i(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupRjljd6i3 = rjljd6i(viewFindViewById9, viewFindViewById6);
        bsO5Vo(viewGroupRjljd6i2);
        n84TFkA9(viewGroupRjljd6i3);
        c1pvtY(viewGroupRjljd6i);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupRjljd6i == null || viewGroupRjljd6i.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupRjljd6i3 == null || viewGroupRjljd6i3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupRjljd6i2 != null && (viewFindViewById2 = viewGroupRjljd6i2.findViewById(phbrmr.XbU7b.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.eTQUrp;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.osx7Pl0E == null && this.dUI84 == null) ? null : viewGroupRjljd6i.findViewById(phbrmr.XbU7b.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupRjljd6i2 != null && (viewFindViewById = viewGroupRjljd6i2.findViewById(phbrmr.XbU7b.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.dUI84;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).setHasDecor(z11, z12);
        }
        if (!z10) {
            View view = this.dUI84;
            if (view == null) {
                view = this.eTQUrp;
            }
            if (view != null) {
                mTWLV(viewGroupRjljd6i2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.dUI84;
        if (listView2 == null || (listAdapter = this.egsKh) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i13 = this.ceTXybVl;
        if (i13 > -1) {
            listView2.setItemChecked(i13, true);
            listView2.setSelection(i13);
        }
    }

    public Button eLbhX59K(int i10) {
        if (i10 == -3) {
            return this.sMxPLer;
        }
        if (i10 == -2) {
            return this.rtsRj;
        }
        if (i10 != -1) {
            return null;
        }
        return this.yxejkub;
    }

    public ListView ivfTYNl() {
        return this.dUI84;
    }

    public void jAM6dcNA(int i10) {
        this.oZ7qYn = null;
        this.rjljd6i = i10;
        this.uYRSwDm = false;
    }

    public final void mTWLV(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.eLbhX59K.findViewById(phbrmr.XbU7b.scrollIndicatorUp);
        View viewFindViewById2 = this.eLbhX59K.findViewById(phbrmr.XbU7b.scrollIndicatorDown);
        B7egvu.pfHToxF(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    public final void n84TFkA9(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.yxejkub = button;
        button.setOnClickListener(this.rrOpSI);
        if (TextUtils.isEmpty(this.mTWLV) && this.jAM6dcNA == null) {
            this.yxejkub.setVisibility(8);
            i10 = 0;
        } else {
            this.yxejkub.setText(this.mTWLV);
            Drawable drawable = this.jAM6dcNA;
            if (drawable != null) {
                int i11 = this.zDWsfFRp;
                drawable.setBounds(0, 0, i11, i11);
                this.yxejkub.setCompoundDrawables(this.jAM6dcNA, null, null, null);
            }
            this.yxejkub.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.rtsRj = button2;
        button2.setOnClickListener(this.rrOpSI);
        if (TextUtils.isEmpty(this.oyaOvpOs) && this.bsO5Vo == null) {
            this.rtsRj.setVisibility(8);
        } else {
            this.rtsRj.setText(this.oyaOvpOs);
            Drawable drawable2 = this.bsO5Vo;
            if (drawable2 != null) {
                int i12 = this.zDWsfFRp;
                drawable2.setBounds(0, 0, i12, i12);
                this.rtsRj.setCompoundDrawables(this.bsO5Vo, null, null, null);
            }
            this.rtsRj.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.sMxPLer = button3;
        button3.setOnClickListener(this.rrOpSI);
        if (TextUtils.isEmpty(this.c1pvtY) && this.mK94T == null) {
            this.sMxPLer.setVisibility(8);
        } else {
            this.sMxPLer.setText(this.c1pvtY);
            Drawable drawable3 = this.mK94T;
            if (drawable3 != null) {
                int i13 = this.zDWsfFRp;
                drawable3.setBounds(0, 0, i13, i13);
                this.sMxPLer.setCompoundDrawables(this.mK94T, null, null, null);
            }
            this.sMxPLer.setVisibility(0);
            i10 |= 4;
        }
        if (mK94T(this.eszJ2B0a)) {
            if (i10 == 1) {
                aXYSYCVY(this.yxejkub);
            } else if (i10 == 2) {
                aXYSYCVY(this.rtsRj);
            } else if (i10 == 4) {
                aXYSYCVY(this.sMxPLer);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public boolean oZ7qYn(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.eTQUrp;
        return nestedScrollView != null && nestedScrollView.uYRSwDm(keyEvent);
    }

    public void osx7Pl0E() {
        this.aXYSYCVY.setContentView(zPJpxWz());
        eImdmIyv();
    }

    public void oyaOvpOs(View view, int i10, int i11, int i12, int i13) {
        this.oZ7qYn = view;
        this.rjljd6i = 0;
        this.uYRSwDm = true;
        this.zPJpxWz = i10;
        this.qLLw0g = i11;
        this.q1ORKN = i12;
        this.uTIfLNK0 = i13;
    }

    public void q1ORKN(View view) {
        this.z3luKc = view;
    }

    public void qLLw0g(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.m7KrVcu.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.c1pvtY = charSequence;
            this.eImdmIyv = message;
            this.mK94T = drawable;
        } else if (i10 == -2) {
            this.oyaOvpOs = charSequence;
            this.n84TFkA9 = message;
            this.bsO5Vo = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.mTWLV = charSequence;
            this.rJCQt16 = message;
            this.jAM6dcNA = drawable;
        }
    }

    public void rJCQt16(CharSequence charSequence) {
        this.ivfTYNl = charSequence;
        TextView textView = this.gA0EO;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final ViewGroup rjljd6i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public void rtsRj(View view) {
        this.oZ7qYn = view;
        this.rjljd6i = 0;
        this.uYRSwDm = false;
    }

    public final void sMxPLer(ViewGroup viewGroup) {
        View viewInflate = this.oZ7qYn;
        if (viewInflate == null) {
            viewInflate = this.rjljd6i != 0 ? LayoutInflater.from(this.eszJ2B0a).inflate(this.rjljd6i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !eszJ2B0a(viewInflate)) {
            this.eLbhX59K.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.eLbhX59K.findViewById(phbrmr.XbU7b.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.uYRSwDm) {
            frameLayout.setPadding(this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0);
        }
        if (this.dUI84 != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    public void uTIfLNK0(int i10) {
        this.wtGiK9b = null;
        this.nyeBEo = i10;
        ImageView imageView = this.jdF33N;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.jdF33N.setImageResource(this.nyeBEo);
            }
        }
    }

    public void uYRSwDm(Drawable drawable) {
        this.wtGiK9b = drawable;
        this.nyeBEo = 0;
        ImageView imageView = this.jdF33N;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.jdF33N.setImageDrawable(drawable);
            }
        }
    }

    public void yxejkub(CharSequence charSequence) {
        this.osx7Pl0E = charSequence;
        TextView textView = this.fk0tr;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public int zDWsfFRp(int i10) {
        TypedValue typedValue = new TypedValue();
        this.eszJ2B0a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public final int zPJpxWz() {
        int i10 = this.f4bPf;
        if (i10 == 0) {
            return this.d3penA;
        }
        return this.sVizei == 1 ? i10 : this.d3penA;
    }
}
