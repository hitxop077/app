package com.paytmbank.walletnew;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class r extends q {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final androidx.databinding.VI3TfJlk.HicDZW f3716T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final SparseIntArray f3717U;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final RelativeLayout f3718O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final ImageView f3719P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final TextView f3720Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public MY3jR f3721R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f3722S;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements View.OnClickListener {
        public A0 njNibPNp;

        public MY3jR eszJ2B0a(A0 a10) {
            this.njNibPNp = a10;
            if (a10 == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.mdZSo(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3717U = sparseIntArray;
        sparseIntArray.put(IN53Wicu.stub, 22);
        sparseIntArray.put(IN53Wicu.lyt_bottom_tab_bar, 23);
        sparseIntArray.put(IN53Wicu.scrollView, 24);
        sparseIntArray.put(IN53Wicu.scrollViewContainer, 25);
        sparseIntArray.put(IN53Wicu.addMoneyToWalletDetailFragment, 26);
        sparseIntArray.put(IN53Wicu.fl_adv, 27);
        sparseIntArray.put(IN53Wicu.barrier, 28);
        sparseIntArray.put(IN53Wicu.addMoneyImv, 29);
        sparseIntArray.put(IN53Wicu.addMoneyTv, 30);
        sparseIntArray.put(IN53Wicu.sendMoneyImv, 31);
        sparseIntArray.put(IN53Wicu.sendMoneyTv, 32);
        sparseIntArray.put(IN53Wicu.passbookImv, 33);
        sparseIntArray.put(IN53Wicu.viewPassbookTv, 34);
        sparseIntArray.put(IN53Wicu.dlInvoiceImv, 35);
        sparseIntArray.put(IN53Wicu.dlInvoiceTv, 36);
        sparseIntArray.put(IN53Wicu.cstHelpImv, 37);
        sparseIntArray.put(IN53Wicu.cstHelpTv, 38);
        sparseIntArray.put(IN53Wicu.deals_fragment_container, 39);
    }

    public r(androidx.databinding.XbU7b xbU7b, View view) {
        this(xbU7b, view, androidx.databinding.VI3TfJlk.mapBindings(xbU7b, view, 40, f3716T, f3717U));
    }

    @Override // com.paytmbank.walletnew.q
    public void a(A0 a10) {
        this.f3688M = a10;
        synchronized (this) {
            this.f3722S |= 4;
        }
        notifyPropertyChanged(W6mYC.eLbhX59K);
        super.requestRebind();
    }

    public final boolean b(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3722S |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x014b  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:117:0x015a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0161  */
    /* JADX WARN: Code duplicated, block: B:122:0x0167  */
    /* JADX WARN: Code duplicated, block: B:124:0x016b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174  */
    /* JADX WARN: Code duplicated, block: B:130:0x017a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0183  */
    /* JADX WARN: Code duplicated, block: B:135:0x0189  */
    /* JADX WARN: Code duplicated, block: B:137:0x018d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0198  */
    /* JADX WARN: Code duplicated, block: B:142:0x019a  */
    /* JADX WARN: Code duplicated, block: B:143:0x019c  */
    /* JADX WARN: Code duplicated, block: B:145:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:160:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:162:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:164:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0210  */
    /* JADX WARN: Code duplicated, block: B:172:0x023a  */
    /* JADX WARN: Code duplicated, block: B:175:0x025e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0269  */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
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
        MY3jR mY3jR;
        String str;
        long j11;
        long j12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long j13;
        boolean z15;
        boolean z16;
        boolean z17;
        long j14;
        long j15;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        long j16;
        boolean z25;
        boolean z26;
        long j17;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        SubscriptionDetail subscriptionDetail;
        synchronized (this) {
            j10 = this.f3722S;
            this.f3722S = 0L;
        }
        A0 a10 = this.f3688M;
        Q1tGL q1tGL = this.f3687L;
        U080F u080f = this.f3689N;
        SubscriptionDetail subscriptionDetail2 = null;
        mY3jREszJ2B0a = null;
        MY3jR mY3jREszJ2B0a = null;
        if ((55 & j10) != 0) {
            if ((j10 & 37) == 0) {
                str = null;
            } else {
                androidx.databinding.JQAVH jqavhAJzbOa5L = a10 != null ? a10.aJzbOa5L() : null;
                updateRegistration(0, jqavhAJzbOa5L);
                if (jqavhAJzbOa5L != null) {
                    str = (String) jqavhAJzbOa5L.get();
                } else {
                    str = null;
                }
            }
            if ((j10 & 54) == 0) {
                subscriptionDetail = null;
            } else {
                androidx.databinding.JQAVH jqavhJcL6PiUV = a10 != null ? a10.jcL6PiUV() : null;
                updateRegistration(1, jqavhJcL6PiUV);
                if (jqavhJcL6PiUV != null) {
                    subscriptionDetail = (SubscriptionDetail) jqavhJcL6PiUV.get();
                } else {
                    subscriptionDetail = null;
                }
            }
            if ((j10 & 36) != 0 && a10 != null) {
                MY3jR mY3jR2 = this.f3721R;
                if (mY3jR2 == null) {
                    mY3jR2 = new MY3jR();
                    this.f3721R = mY3jR2;
                }
                mY3jREszJ2B0a = mY3jR2.eszJ2B0a(a10);
            }
            mY3jR = mY3jREszJ2B0a;
            subscriptionDetail2 = subscriptionDetail;
        } else {
            mY3jR = null;
            str = null;
        }
        long j18 = j10 & 56;
        if (j18 != 0) {
            Q1tGL q1tGL2 = Q1tGL.SUCCESS_INITIAL;
            z14 = q1tGL != q1tGL2;
            if (j18 != 0) {
                j10 = z14 ? j10 | 8192 : j10 | 4096;
            }
            long j19 = j10 & 40;
            j11 = 36;
            if (j19 != 0) {
                z11 = q1tGL == Q1tGL.SUCCESS_DETAIL;
                z12 = q1tGL == Q1tGL.LOADING;
                z10 = q1tGL == q1tGL2;
                j12 = 54;
                z13 = q1tGL != Q1tGL.INITIAL;
                if (j19 != 0) {
                    j10 = z12 ? j10 | 512 : j10 | 256;
                }
                if ((j10 & 40) != 0) {
                    j10 |= z10 ? 32768L : 16384L;
                }
            } else {
                j12 = 54;
                z10 = false;
                z11 = false;
                z12 = false;
                z13 = false;
            }
        } else {
            j11 = 36;
            j12 = 54;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if ((j10 & 62) != 0) {
            long j20 = j10 & 48;
            if (j20 != 0) {
                z15 = u080f == U080F.FAILURE;
                j13 = 37;
                z16 = u080f == U080F.SUCCESS;
                if (j20 != 0) {
                    j10 |= z16 ? 2176L : 1088L;
                }
            } else {
                j13 = 37;
                z15 = false;
                z16 = false;
            }
            long j21 = j10 & 56;
            if (j21 != 0) {
                z17 = u080f != U080F.NO_STATE;
                if (j21 != 0) {
                    j10 = z17 ? j10 | 131072 : j10 | 65536;
                }
            }
            j14 = j10 & 48;
            j15 = j10;
            if (j14 != 0) {
                z18 = false;
            } else if (z16) {
                z18 = true;
            } else {
                z18 = z15;
            }
            if ((j15 & 256) == 0 && q1tGL == Q1tGL.INITIAL) {
                z19 = true;
            } else {
                z19 = false;
            }
            if ((j15 & 131072) != 0) {
                z20 = z19;
                z21 = q1tGL == Q1tGL.PENDING;
                if ((j15 & 8192) == 0 && u080f == U080F.NO_STATE) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if ((j15 & 1024) != 0) {
                    z23 = z21;
                    z24 = u080f == U080F.PENDING;
                    j16 = j15 & 40;
                    if (j16 != 0) {
                        z25 = false;
                    } else if (z10) {
                        z25 = true;
                    } else {
                        z25 = z11;
                    }
                    if (j16 != 0) {
                        z26 = false;
                    } else if (z12) {
                        z26 = true;
                    } else {
                        z26 = z20;
                    }
                    if (j14 != 0) {
                        z24 = false;
                    } else if (z16) {
                        z24 = true;
                    }
                    j17 = j15 & 56;
                    if (j17 != 0) {
                        if (!z14) {
                            z22 = false;
                        }
                        if (z17) {
                            z30 = z23;
                        } else {
                            z30 = false;
                        }
                        z27 = !z22;
                        z29 = z22;
                        z28 = z30;
                    } else {
                        z27 = false;
                        z28 = false;
                        z29 = false;
                    }
                    if (j17 != 0) {
                        Ogjrh.aXYSYCVY(this.f3693d, z28);
                        Ogjrh.aXYSYCVY(this.f3719P, z27);
                        Ogjrh.aXYSYCVY(this.f3683H, z29);
                    }
                    if (j14 != 0) {
                        Ogjrh.aXYSYCVY(this.f3694e, z17);
                        Ogjrh.aXYSYCVY(this.f3678C, z18);
                        Ogjrh.zDWsfFRp(this.f3679D, u080f);
                        Ogjrh.aXYSYCVY(this.f3680E, z15);
                        Ogjrh.dUI84(this.f3681F, u080f);
                        Ogjrh.aXYSYCVY(this.f3682G, z24);
                    }
                    if ((j15 & j11) != 0) {
                        this.f3695f.setOnClickListener(mY3jR);
                        this.f3707r.setOnClickListener(mY3jR);
                        this.f3708s.setOnClickListener(mY3jR);
                        this.f3709t.setOnClickListener(mY3jR);
                        this.f3710u.setOnClickListener(mY3jR);
                        this.f3711v.setOnClickListener(mY3jR);
                        this.f3676A.setOnClickListener(mY3jR);
                        this.f3679D.setOnClickListener(mY3jR);
                    }
                    if (j16 != 0) {
                        Ogjrh.aXYSYCVY(this.f3704o, z26);
                        Ogjrh.aXYSYCVY(this.f3720Q, z13);
                        Ogjrh.aXYSYCVY(this.f3707r, z25);
                        Ogjrh.aXYSYCVY(this.f3711v, z25);
                        Ogjrh.aXYSYCVY(this.f3676A, z11);
                        Ogjrh.aXYSYCVY(this.f3686K, z13);
                    }
                    if ((j15 & j12) != 0) {
                        Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
                    }
                    if ((j15 & j13) != 0) {
                        cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
                    }
                }
                z23 = z21;
                j16 = j15 & 40;
                if (j16 != 0) {
                    z25 = false;
                } else if (z10) {
                    z25 = true;
                } else {
                    z25 = z11;
                }
                if (j16 != 0) {
                    z26 = false;
                } else if (z12) {
                    z26 = true;
                } else {
                    z26 = z20;
                }
                if (j14 != 0) {
                    z24 = false;
                } else if (z16) {
                    z24 = true;
                }
                j17 = j15 & 56;
                if (j17 != 0) {
                    if (!z14) {
                        z22 = false;
                    }
                    if (z17) {
                        z30 = z23;
                    } else {
                        z30 = false;
                    }
                    z27 = !z22;
                    z29 = z22;
                    z28 = z30;
                } else {
                    z27 = false;
                    z28 = false;
                    z29 = false;
                }
                if (j17 != 0) {
                    Ogjrh.aXYSYCVY(this.f3693d, z28);
                    Ogjrh.aXYSYCVY(this.f3719P, z27);
                    Ogjrh.aXYSYCVY(this.f3683H, z29);
                }
                if (j14 != 0) {
                    Ogjrh.aXYSYCVY(this.f3694e, z17);
                    Ogjrh.aXYSYCVY(this.f3678C, z18);
                    Ogjrh.zDWsfFRp(this.f3679D, u080f);
                    Ogjrh.aXYSYCVY(this.f3680E, z15);
                    Ogjrh.dUI84(this.f3681F, u080f);
                    Ogjrh.aXYSYCVY(this.f3682G, z24);
                }
                if ((j15 & j11) != 0) {
                    this.f3695f.setOnClickListener(mY3jR);
                    this.f3707r.setOnClickListener(mY3jR);
                    this.f3708s.setOnClickListener(mY3jR);
                    this.f3709t.setOnClickListener(mY3jR);
                    this.f3710u.setOnClickListener(mY3jR);
                    this.f3711v.setOnClickListener(mY3jR);
                    this.f3676A.setOnClickListener(mY3jR);
                    this.f3679D.setOnClickListener(mY3jR);
                }
                if (j16 != 0) {
                    Ogjrh.aXYSYCVY(this.f3704o, z26);
                    Ogjrh.aXYSYCVY(this.f3720Q, z13);
                    Ogjrh.aXYSYCVY(this.f3707r, z25);
                    Ogjrh.aXYSYCVY(this.f3711v, z25);
                    Ogjrh.aXYSYCVY(this.f3676A, z11);
                    Ogjrh.aXYSYCVY(this.f3686K, z13);
                }
                if ((j15 & j12) != 0) {
                    Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
                }
                if ((j15 & j13) != 0) {
                    cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
                }
            }
            z20 = z19;
            if ((j15 & 8192) == 0) {
                z22 = false;
            } else {
                z22 = false;
            }
            if ((j15 & 1024) != 0) {
                z23 = z21;
                if (u080f == U080F.PENDING) {
                }
                j16 = j15 & 40;
                if (j16 != 0) {
                    z25 = false;
                } else if (z10) {
                    z25 = true;
                } else {
                    z25 = z11;
                }
                if (j16 != 0) {
                    z26 = false;
                } else if (z12) {
                    z26 = true;
                } else {
                    z26 = z20;
                }
                if (j14 != 0) {
                    z24 = false;
                } else if (z16) {
                    z24 = true;
                }
                j17 = j15 & 56;
                if (j17 != 0) {
                    if (!z14) {
                        z22 = false;
                    }
                    if (z17) {
                        z30 = z23;
                    } else {
                        z30 = false;
                    }
                    z27 = !z22;
                    z29 = z22;
                    z28 = z30;
                } else {
                    z27 = false;
                    z28 = false;
                    z29 = false;
                }
                if (j17 != 0) {
                    Ogjrh.aXYSYCVY(this.f3693d, z28);
                    Ogjrh.aXYSYCVY(this.f3719P, z27);
                    Ogjrh.aXYSYCVY(this.f3683H, z29);
                }
                if (j14 != 0) {
                    Ogjrh.aXYSYCVY(this.f3694e, z17);
                    Ogjrh.aXYSYCVY(this.f3678C, z18);
                    Ogjrh.zDWsfFRp(this.f3679D, u080f);
                    Ogjrh.aXYSYCVY(this.f3680E, z15);
                    Ogjrh.dUI84(this.f3681F, u080f);
                    Ogjrh.aXYSYCVY(this.f3682G, z24);
                }
                if ((j15 & j11) != 0) {
                    this.f3695f.setOnClickListener(mY3jR);
                    this.f3707r.setOnClickListener(mY3jR);
                    this.f3708s.setOnClickListener(mY3jR);
                    this.f3709t.setOnClickListener(mY3jR);
                    this.f3710u.setOnClickListener(mY3jR);
                    this.f3711v.setOnClickListener(mY3jR);
                    this.f3676A.setOnClickListener(mY3jR);
                    this.f3679D.setOnClickListener(mY3jR);
                }
                if (j16 != 0) {
                    Ogjrh.aXYSYCVY(this.f3704o, z26);
                    Ogjrh.aXYSYCVY(this.f3720Q, z13);
                    Ogjrh.aXYSYCVY(this.f3707r, z25);
                    Ogjrh.aXYSYCVY(this.f3711v, z25);
                    Ogjrh.aXYSYCVY(this.f3676A, z11);
                    Ogjrh.aXYSYCVY(this.f3686K, z13);
                }
                if ((j15 & j12) != 0) {
                    Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
                }
                if ((j15 & j13) != 0) {
                    cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
                }
            }
            z23 = z21;
            j16 = j15 & 40;
            if (j16 != 0) {
                z25 = false;
            } else if (z10) {
                z25 = true;
            } else {
                z25 = z11;
            }
            if (j16 != 0) {
                z26 = false;
            } else if (z12) {
                z26 = true;
            } else {
                z26 = z20;
            }
            if (j14 != 0) {
                z24 = false;
            } else if (z16) {
                z24 = true;
            }
            j17 = j15 & 56;
            if (j17 != 0) {
                if (!z14) {
                    z22 = false;
                }
                if (z17) {
                    z30 = z23;
                } else {
                    z30 = false;
                }
                z27 = !z22;
                z29 = z22;
                z28 = z30;
            } else {
                z27 = false;
                z28 = false;
                z29 = false;
            }
            if (j17 != 0) {
                Ogjrh.aXYSYCVY(this.f3693d, z28);
                Ogjrh.aXYSYCVY(this.f3719P, z27);
                Ogjrh.aXYSYCVY(this.f3683H, z29);
            }
            if (j14 != 0) {
                Ogjrh.aXYSYCVY(this.f3694e, z17);
                Ogjrh.aXYSYCVY(this.f3678C, z18);
                Ogjrh.zDWsfFRp(this.f3679D, u080f);
                Ogjrh.aXYSYCVY(this.f3680E, z15);
                Ogjrh.dUI84(this.f3681F, u080f);
                Ogjrh.aXYSYCVY(this.f3682G, z24);
            }
            if ((j15 & j11) != 0) {
                this.f3695f.setOnClickListener(mY3jR);
                this.f3707r.setOnClickListener(mY3jR);
                this.f3708s.setOnClickListener(mY3jR);
                this.f3709t.setOnClickListener(mY3jR);
                this.f3710u.setOnClickListener(mY3jR);
                this.f3711v.setOnClickListener(mY3jR);
                this.f3676A.setOnClickListener(mY3jR);
                this.f3679D.setOnClickListener(mY3jR);
            }
            if (j16 != 0) {
                Ogjrh.aXYSYCVY(this.f3704o, z26);
                Ogjrh.aXYSYCVY(this.f3720Q, z13);
                Ogjrh.aXYSYCVY(this.f3707r, z25);
                Ogjrh.aXYSYCVY(this.f3711v, z25);
                Ogjrh.aXYSYCVY(this.f3676A, z11);
                Ogjrh.aXYSYCVY(this.f3686K, z13);
            }
            if ((j15 & j12) != 0) {
                Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
            }
            if ((j15 & j13) != 0) {
                cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
            }
        }
        j13 = 37;
        z15 = false;
        z16 = false;
        z17 = false;
        j14 = j10 & 48;
        j15 = j10;
        if (j14 != 0) {
            z18 = false;
        } else if (z16) {
            z18 = true;
        } else {
            z18 = z15;
        }
        if ((j15 & 256) == 0) {
            z19 = false;
        } else {
            z19 = false;
        }
        if ((j15 & 131072) != 0) {
            z20 = z19;
            if (q1tGL == Q1tGL.PENDING) {
            }
            if ((j15 & 8192) == 0) {
                z22 = false;
            } else {
                z22 = false;
            }
            if ((j15 & 1024) != 0) {
                z23 = z21;
                if (u080f == U080F.PENDING) {
                }
                j16 = j15 & 40;
                if (j16 != 0) {
                    z25 = false;
                } else if (z10) {
                    z25 = true;
                } else {
                    z25 = z11;
                }
                if (j16 != 0) {
                    z26 = false;
                } else if (z12) {
                    z26 = true;
                } else {
                    z26 = z20;
                }
                if (j14 != 0) {
                    z24 = false;
                } else if (z16) {
                    z24 = true;
                }
                j17 = j15 & 56;
                if (j17 != 0) {
                    if (!z14) {
                        z22 = false;
                    }
                    if (z17) {
                        z30 = z23;
                    } else {
                        z30 = false;
                    }
                    z27 = !z22;
                    z29 = z22;
                    z28 = z30;
                } else {
                    z27 = false;
                    z28 = false;
                    z29 = false;
                }
                if (j17 != 0) {
                    Ogjrh.aXYSYCVY(this.f3693d, z28);
                    Ogjrh.aXYSYCVY(this.f3719P, z27);
                    Ogjrh.aXYSYCVY(this.f3683H, z29);
                }
                if (j14 != 0) {
                    Ogjrh.aXYSYCVY(this.f3694e, z17);
                    Ogjrh.aXYSYCVY(this.f3678C, z18);
                    Ogjrh.zDWsfFRp(this.f3679D, u080f);
                    Ogjrh.aXYSYCVY(this.f3680E, z15);
                    Ogjrh.dUI84(this.f3681F, u080f);
                    Ogjrh.aXYSYCVY(this.f3682G, z24);
                }
                if ((j15 & j11) != 0) {
                    this.f3695f.setOnClickListener(mY3jR);
                    this.f3707r.setOnClickListener(mY3jR);
                    this.f3708s.setOnClickListener(mY3jR);
                    this.f3709t.setOnClickListener(mY3jR);
                    this.f3710u.setOnClickListener(mY3jR);
                    this.f3711v.setOnClickListener(mY3jR);
                    this.f3676A.setOnClickListener(mY3jR);
                    this.f3679D.setOnClickListener(mY3jR);
                }
                if (j16 != 0) {
                    Ogjrh.aXYSYCVY(this.f3704o, z26);
                    Ogjrh.aXYSYCVY(this.f3720Q, z13);
                    Ogjrh.aXYSYCVY(this.f3707r, z25);
                    Ogjrh.aXYSYCVY(this.f3711v, z25);
                    Ogjrh.aXYSYCVY(this.f3676A, z11);
                    Ogjrh.aXYSYCVY(this.f3686K, z13);
                }
                if ((j15 & j12) != 0) {
                    Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
                }
                if ((j15 & j13) != 0) {
                    cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
                }
            }
            z23 = z21;
            j16 = j15 & 40;
            if (j16 != 0) {
                z25 = false;
            } else if (z10) {
                z25 = true;
            } else {
                z25 = z11;
            }
            if (j16 != 0) {
                z26 = false;
            } else if (z12) {
                z26 = true;
            } else {
                z26 = z20;
            }
            if (j14 != 0) {
                z24 = false;
            } else if (z16) {
                z24 = true;
            }
            j17 = j15 & 56;
            if (j17 != 0) {
                if (!z14) {
                    z22 = false;
                }
                if (z17) {
                    z30 = z23;
                } else {
                    z30 = false;
                }
                z27 = !z22;
                z29 = z22;
                z28 = z30;
            } else {
                z27 = false;
                z28 = false;
                z29 = false;
            }
            if (j17 != 0) {
                Ogjrh.aXYSYCVY(this.f3693d, z28);
                Ogjrh.aXYSYCVY(this.f3719P, z27);
                Ogjrh.aXYSYCVY(this.f3683H, z29);
            }
            if (j14 != 0) {
                Ogjrh.aXYSYCVY(this.f3694e, z17);
                Ogjrh.aXYSYCVY(this.f3678C, z18);
                Ogjrh.zDWsfFRp(this.f3679D, u080f);
                Ogjrh.aXYSYCVY(this.f3680E, z15);
                Ogjrh.dUI84(this.f3681F, u080f);
                Ogjrh.aXYSYCVY(this.f3682G, z24);
            }
            if ((j15 & j11) != 0) {
                this.f3695f.setOnClickListener(mY3jR);
                this.f3707r.setOnClickListener(mY3jR);
                this.f3708s.setOnClickListener(mY3jR);
                this.f3709t.setOnClickListener(mY3jR);
                this.f3710u.setOnClickListener(mY3jR);
                this.f3711v.setOnClickListener(mY3jR);
                this.f3676A.setOnClickListener(mY3jR);
                this.f3679D.setOnClickListener(mY3jR);
            }
            if (j16 != 0) {
                Ogjrh.aXYSYCVY(this.f3704o, z26);
                Ogjrh.aXYSYCVY(this.f3720Q, z13);
                Ogjrh.aXYSYCVY(this.f3707r, z25);
                Ogjrh.aXYSYCVY(this.f3711v, z25);
                Ogjrh.aXYSYCVY(this.f3676A, z11);
                Ogjrh.aXYSYCVY(this.f3686K, z13);
            }
            if ((j15 & j12) != 0) {
                Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
            }
            if ((j15 & j13) != 0) {
                cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
            }
        }
        z20 = z19;
        if ((j15 & 8192) == 0) {
            z22 = false;
        } else {
            z22 = false;
        }
        if ((j15 & 1024) != 0) {
            z23 = z21;
            if (u080f == U080F.PENDING) {
            }
            j16 = j15 & 40;
            if (j16 != 0) {
                z25 = false;
            } else if (z10) {
                z25 = true;
            } else {
                z25 = z11;
            }
            if (j16 != 0) {
                z26 = false;
            } else if (z12) {
                z26 = true;
            } else {
                z26 = z20;
            }
            if (j14 != 0) {
                z24 = false;
            } else if (z16) {
                z24 = true;
            }
            j17 = j15 & 56;
            if (j17 != 0) {
                if (!z14) {
                    z22 = false;
                }
                if (z17) {
                    z30 = z23;
                } else {
                    z30 = false;
                }
                z27 = !z22;
                z29 = z22;
                z28 = z30;
            } else {
                z27 = false;
                z28 = false;
                z29 = false;
            }
            if (j17 != 0) {
                Ogjrh.aXYSYCVY(this.f3693d, z28);
                Ogjrh.aXYSYCVY(this.f3719P, z27);
                Ogjrh.aXYSYCVY(this.f3683H, z29);
            }
            if (j14 != 0) {
                Ogjrh.aXYSYCVY(this.f3694e, z17);
                Ogjrh.aXYSYCVY(this.f3678C, z18);
                Ogjrh.zDWsfFRp(this.f3679D, u080f);
                Ogjrh.aXYSYCVY(this.f3680E, z15);
                Ogjrh.dUI84(this.f3681F, u080f);
                Ogjrh.aXYSYCVY(this.f3682G, z24);
            }
            if ((j15 & j11) != 0) {
                this.f3695f.setOnClickListener(mY3jR);
                this.f3707r.setOnClickListener(mY3jR);
                this.f3708s.setOnClickListener(mY3jR);
                this.f3709t.setOnClickListener(mY3jR);
                this.f3710u.setOnClickListener(mY3jR);
                this.f3711v.setOnClickListener(mY3jR);
                this.f3676A.setOnClickListener(mY3jR);
                this.f3679D.setOnClickListener(mY3jR);
            }
            if (j16 != 0) {
                Ogjrh.aXYSYCVY(this.f3704o, z26);
                Ogjrh.aXYSYCVY(this.f3720Q, z13);
                Ogjrh.aXYSYCVY(this.f3707r, z25);
                Ogjrh.aXYSYCVY(this.f3711v, z25);
                Ogjrh.aXYSYCVY(this.f3676A, z11);
                Ogjrh.aXYSYCVY(this.f3686K, z13);
            }
            if ((j15 & j12) != 0) {
                Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
            }
            if ((j15 & j13) != 0) {
                cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
            }
        }
        z23 = z21;
        j16 = j15 & 40;
        if (j16 != 0) {
            z25 = false;
        } else if (z10) {
            z25 = true;
        } else {
            z25 = z11;
        }
        if (j16 != 0) {
            z26 = false;
        } else if (z12) {
            z26 = true;
        } else {
            z26 = z20;
        }
        if (j14 != 0) {
            z24 = false;
        } else if (z16) {
            z24 = true;
        }
        j17 = j15 & 56;
        if (j17 != 0) {
            if (!z14) {
                z22 = false;
            }
            if (z17) {
                z30 = z23;
            } else {
                z30 = false;
            }
            z27 = !z22;
            z29 = z22;
            z28 = z30;
        } else {
            z27 = false;
            z28 = false;
            z29 = false;
        }
        if (j17 != 0) {
            Ogjrh.aXYSYCVY(this.f3693d, z28);
            Ogjrh.aXYSYCVY(this.f3719P, z27);
            Ogjrh.aXYSYCVY(this.f3683H, z29);
        }
        if (j14 != 0) {
            Ogjrh.aXYSYCVY(this.f3694e, z17);
            Ogjrh.aXYSYCVY(this.f3678C, z18);
            Ogjrh.zDWsfFRp(this.f3679D, u080f);
            Ogjrh.aXYSYCVY(this.f3680E, z15);
            Ogjrh.dUI84(this.f3681F, u080f);
            Ogjrh.aXYSYCVY(this.f3682G, z24);
        }
        if ((j15 & j11) != 0) {
            this.f3695f.setOnClickListener(mY3jR);
            this.f3707r.setOnClickListener(mY3jR);
            this.f3708s.setOnClickListener(mY3jR);
            this.f3709t.setOnClickListener(mY3jR);
            this.f3710u.setOnClickListener(mY3jR);
            this.f3711v.setOnClickListener(mY3jR);
            this.f3676A.setOnClickListener(mY3jR);
            this.f3679D.setOnClickListener(mY3jR);
        }
        if (j16 != 0) {
            Ogjrh.aXYSYCVY(this.f3704o, z26);
            Ogjrh.aXYSYCVY(this.f3720Q, z13);
            Ogjrh.aXYSYCVY(this.f3707r, z25);
            Ogjrh.aXYSYCVY(this.f3711v, z25);
            Ogjrh.aXYSYCVY(this.f3676A, z11);
            Ogjrh.aXYSYCVY(this.f3686K, z13);
        }
        if ((j15 & j12) != 0) {
            Ogjrh.ivfTYNl(this.f3678C, u080f, subscriptionDetail2);
        }
        if ((j15 & j13) != 0) {
            cozkde5.XbU7b.osx7Pl0E(this.f3685J, str);
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f3722S != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.VI3TfJlk
    public void invalidateAll() {
        synchronized (this) {
            this.f3722S = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean onFieldChange(int i10, Object obj, int i11) {
        if (i10 == 0) {
            return b((androidx.databinding.JQAVH) obj, i11);
        }
        if (i10 != 1) {
            return false;
        }
        return a((androidx.databinding.JQAVH) obj, i11);
    }

    @Override // androidx.databinding.VI3TfJlk
    public boolean setVariable(int i10, Object obj) {
        if (W6mYC.eLbhX59K == i10) {
            a((A0) obj);
            return true;
        }
        if (W6mYC.ivfTYNl == i10) {
            a((Q1tGL) obj);
            return true;
        }
        if (W6mYC.osx7Pl0E != i10) {
            return false;
        }
        a((U080F) obj);
        return true;
    }

    public r(androidx.databinding.XbU7b xbU7b, View view, Object[] objArr) {
        super(xbU7b, view, 2, (ImageView) objArr[29], (FragmentContainerView) objArr[26], (TextView) objArr[30], (AppCompatTextView) objArr[4], (ConstraintLayout) objArr[5], (ImageView) objArr[2], (Barrier) objArr[28], (RelativeLayout) objArr[21], (ImageView) objArr[37], (TextView) objArr[38], (LinearLayout) objArr[39], (ImageView) objArr[35], (TextView) objArr[36], (FrameLayout) objArr[27], (RelativeLayout) objArr[18], (View) objArr[23], (ImageView) objArr[33], (RelativeLayout) objArr[12], (RelativeLayout) objArr[15], (RelativeLayout) objArr[16], (RelativeLayout) objArr[13], (RelativeLayout) objArr[14], (NestedScrollView) objArr[24], (LinearLayout) objArr[25], (ImageView) objArr[31], (TextView) objArr[32], (ImageView) objArr[3], (View) objArr[22], (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[8], (AppCompatImageView) objArr[9], (AppCompatTextView) objArr[6], (AppCompatImageView) objArr[10], (RelativeLayout) objArr[1], (TextView) objArr[34], (TextView) objArr[11], (LottieAnimationView) objArr[19]);
        this.f3722S = -1L;
        this.f3693d.setTag(null);
        this.f3694e.setTag(null);
        this.f3695f.setTag(null);
        this.f3697h.setTag(null);
        this.f3704o.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f3718O = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[17];
        this.f3719P = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[20];
        this.f3720Q = textView;
        textView.setTag(null);
        this.f3707r.setTag(null);
        this.f3708s.setTag(null);
        this.f3709t.setTag(null);
        this.f3710u.setTag(null);
        this.f3711v.setTag(null);
        this.f3676A.setTag(null);
        this.f3678C.setTag(null);
        this.f3679D.setTag(null);
        this.f3680E.setTag(null);
        this.f3681F.setTag(null);
        this.f3682G.setTag(null);
        this.f3683H.setTag(null);
        this.f3685J.setTag(null);
        this.f3686K.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // com.paytmbank.walletnew.q
    public void a(Q1tGL q1tGL) {
        this.f3687L = q1tGL;
        synchronized (this) {
            this.f3722S |= 8;
        }
        notifyPropertyChanged(W6mYC.ivfTYNl);
        super.requestRebind();
    }

    @Override // com.paytmbank.walletnew.q
    public void a(U080F u080f) {
        this.f3689N = u080f;
        synchronized (this) {
            this.f3722S |= 16;
        }
        notifyPropertyChanged(W6mYC.osx7Pl0E);
        super.requestRebind();
    }

    public final boolean a(androidx.databinding.JQAVH jqavh, int i10) {
        if (i10 != W6mYC.eszJ2B0a) {
            return false;
        }
        synchronized (this) {
            this.f3722S |= 2;
        }
        return true;
    }
}
