package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.paytmbank.walletnew.walletwrapper.WalletRoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class A9 extends z9 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f2166q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final SparseIntArray f2167r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final RelativeLayout f2168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2169p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2167r = sparseIntArray;
        sparseIntArray.put(IN53Wicu.text_view_layout, 5);
        sparseIntArray.put(IN53Wicu.two_mode_auth_layout, 6);
        sparseIntArray.put(IN53Wicu.rb_saved_card_atm_pin, 7);
        sparseIntArray.put(IN53Wicu.rb_saved_card_otp, 8);
        sparseIntArray.put(IN53Wicu.cvv_layout, 9);
        sparseIntArray.put(IN53Wicu.etCvv, 10);
        sparseIntArray.put(IN53Wicu.btnProceed, 11);
        sparseIntArray.put(IN53Wicu.rl_bank_icon, 12);
        sparseIntArray.put(IN53Wicu.iv_saved_card, 13);
    }

    public A9(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 14, f2166q, f2167r));
    }

    @Override // com.paytmbank.walletnew.z9
    public void a(NyWcguYa nyWcguYa) {
        this.f3805n = nyWcguYa;
        synchronized (this) {
            this.f2169p |= 16;
        }
        notifyPropertyChanged(W6mYC.zDWsfFRp);
        super.requestRebind();
    }

    public final boolean b(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f2169p |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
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
    @Override // androidx.databinding.VI3TfJlk
    public void executeBindings() {
        long j10;
        long j11;
        long j12;
        int i10;
        String str;
        String str2;
        boolean z10;
        ObservableInt observableInt;
        androidx.databinding.JQAVH jqavh;
        synchronized (this) {
            j10 = this.f2169p;
            this.f2169p = 0L;
        }
        NyWcguYa nyWcguYa = this.f3805n;
        boolean z11 = false;
        i = 0;
        int i11 = 0;
        if ((63 & j10) != 0) {
            if ((j10 & 49) == 0) {
                z10 = false;
            } else {
                ObservableBoolean observableBoolean = nyWcguYa != null ? nyWcguYa.eLbhX59K : null;
                updateRegistration(0, observableBoolean);
                if (observableBoolean != null) {
                    z10 = observableBoolean.get();
                } else {
                    z10 = false;
                }
            }
            if ((j10 & 50) != 0) {
                j11 = 0;
                androidx.databinding.JQAVH jqavh2 = nyWcguYa != null ? nyWcguYa.aXYSYCVY : null;
                updateRegistration(1, jqavh2);
                if (jqavh2 != null) {
                    str = (String) jqavh2.get();
                }
                if ((j10 & 52) != j11) {
                    if (nyWcguYa != null) {
                        jqavh = nyWcguYa.eszJ2B0a;
                    } else {
                        jqavh = null;
                    }
                    j12 = 56;
                    updateRegistration(2, jqavh);
                    if (jqavh != null) {
                        str2 = (String) jqavh.get();
                    }
                    if ((j10 & j12) != j11) {
                        if (nyWcguYa != null) {
                            observableInt = nyWcguYa.ivfTYNl;
                        } else {
                            observableInt = null;
                        }
                        updateRegistration(3, observableInt);
                        if (observableInt != null) {
                            i11 = observableInt.get();
                        }
                    }
                    i10 = i11;
                    z11 = z10;
                } else {
                    j12 = 56;
                }
                str2 = null;
                if ((j10 & j12) != j11) {
                    if (nyWcguYa != null) {
                        observableInt = nyWcguYa.ivfTYNl;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(3, observableInt);
                    if (observableInt != null) {
                        i11 = observableInt.get();
                    }
                }
                i10 = i11;
                z11 = z10;
            } else {
                j11 = 0;
            }
            str = null;
            if ((j10 & 52) != j11) {
                if (nyWcguYa != null) {
                    jqavh = nyWcguYa.eszJ2B0a;
                } else {
                    jqavh = null;
                }
                j12 = 56;
                updateRegistration(2, jqavh);
                if (jqavh != null) {
                    str2 = (String) jqavh.get();
                }
                if ((j10 & j12) != j11) {
                    if (nyWcguYa != null) {
                        observableInt = nyWcguYa.ivfTYNl;
                    } else {
                        observableInt = null;
                    }
                    updateRegistration(3, observableInt);
                    if (observableInt != null) {
                        i11 = observableInt.get();
                    }
                }
                i10 = i11;
                z11 = z10;
            } else {
                j12 = 56;
            }
            str2 = null;
            if ((j10 & j12) != j11) {
                if (nyWcguYa != null) {
                    observableInt = nyWcguYa.ivfTYNl;
                } else {
                    observableInt = null;
                }
                updateRegistration(3, observableInt);
                if (observableInt != null) {
                    i11 = observableInt.get();
                }
            }
            i10 = i11;
            z11 = z10;
        } else {
            j11 = 0;
            j12 = 56;
            i10 = 0;
            str = null;
            str2 = null;
        }
        if ((j10 & 49) != j11) {
            cozkde5.MY3jR.eszJ2B0a(this.f3796e, z11);
        }
        if ((j10 & 50) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.f3801j, str);
        }
        if ((j10 & 52) != j11) {
            cozkde5.XbU7b.osx7Pl0E(this.f3802k, str2);
        }
        if ((j10 & j12) != j11) {
            this.f3803l.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f2169p != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f2169p = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return a((ObservableBoolean) obj, i11);
        }
        if (i10 == 1) {
            return a((androidx.databinding.JQAVH) obj, i11);
        }
        if (i10 == 2) {
            return b((androidx.databinding.JQAVH) obj, i11);
        }
        if (i10 != 3) {
            return false;
        }
        return a((ObservableInt) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.zDWsfFRp != i10) {
            return false;
        }
        a((NyWcguYa) obj);
        return true;
    }

    public A9(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 4, (LinearLayout) objArr[11], (LinearLayout) objArr[9], (EditText) objArr[10], (ImageView) objArr[13], (RadioButton) objArr[1], (RadioButton) objArr[7], (RadioButton) objArr[8], (RelativeLayout) objArr[12], (LinearLayout) objArr[5], (WalletRoboTextView) objArr[2], (WalletRoboTextView) objArr[3], (WalletRoboTextView) objArr[4], (RadioGroup) objArr[6]);
        this.f2169p = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f2168o = relativeLayout;
        relativeLayout.setTag(null);
        this.f3796e.setTag(null);
        this.f3801j.setTag(null);
        this.f3802k.setTag(null);
        this.f3803l.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public final boolean a(ObservableBoolean observableBoolean, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f2169p |= 1;
        }
        return true;
    }

    public final boolean a(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f2169p |= 2;
        }
        return true;
    }

    public final boolean a(ObservableInt observableInt, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f2169p |= 8;
        }
        return true;
    }
}
