package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class H8UuVVi {
    public static final Pair aXYSYCVY(List list, ZnYtB8l znYtB8l, HicDZW hicDZW, UvR31Td uvR31Td, Function1 function1) {
        Object objDUI84;
        Object objM429constructorimpl;
        Object objDUI85;
        int size = list.size();
        List listMutableListOf = null;
        for (int i10 = 0; i10 < size; i10++) {
            U080F u080f = (U080F) list.get(i10);
            int iEszJ2B0a = u080f.eszJ2B0a();
            LksRT6.MY3jR mY3jR = LksRT6.eszJ2B0a;
            if (LksRT6.ivfTYNl(iEszJ2B0a, mY3jR.aXYSYCVY())) {
                synchronized (hicDZW.zDWsfFRp) {
                    try {
                        HicDZW.AAnYcst aAnYcst = new HicDZW.AAnYcst(u080f, uvR31Td.eszJ2B0a());
                        HicDZW.MY3jR mY3jR2 = (HicDZW.MY3jR) hicDZW.aXYSYCVY.zDWsfFRp(aAnYcst);
                        if (mY3jR2 == null) {
                            mY3jR2 = (HicDZW.MY3jR) hicDZW.eLbhX59K.aXYSYCVY(aAnYcst);
                        }
                        if (mY3jR2 != null) {
                            objDUI84 = mY3jR2.dUI84();
                        } else {
                            Unit unit = Unit.INSTANCE;
                            try {
                                Object objELbhX59K = uvR31Td.eLbhX59K(u080f);
                                HicDZW.osx7Pl0E(hicDZW, u080f, uvR31Td, objELbhX59K, false, 8, null);
                                objDUI84 = objELbhX59K;
                            } catch (Exception e10) {
                                throw new IllegalStateException("Unable to load font " + u080f, e10);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (objDUI84 != null) {
                    return TuplesKt.to(listMutableListOf, AliKj1I.eszJ2B0a(znYtB8l.ivfTYNl(), objDUI84, u080f, znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp()));
                }
                throw new IllegalStateException("Unable to load font " + u080f);
            }
            if (LksRT6.ivfTYNl(iEszJ2B0a, mY3jR.eLbhX59K())) {
                synchronized (hicDZW.zDWsfFRp) {
                    try {
                        HicDZW.AAnYcst aAnYcst2 = new HicDZW.AAnYcst(u080f, uvR31Td.eszJ2B0a());
                        HicDZW.MY3jR mY3jR3 = (HicDZW.MY3jR) hicDZW.aXYSYCVY.zDWsfFRp(aAnYcst2);
                        if (mY3jR3 == null) {
                            mY3jR3 = (HicDZW.MY3jR) hicDZW.eLbhX59K.aXYSYCVY(aAnYcst2);
                        }
                        if (mY3jR3 != null) {
                            objDUI85 = mY3jR3.dUI84();
                        } else {
                            Unit unit2 = Unit.INSTANCE;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM429constructorimpl = Result.m429constructorimpl(uvR31Td.eLbhX59K(u080f));
                            } catch (Throwable th3) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
                            }
                            Object obj = Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl;
                            HicDZW.osx7Pl0E(hicDZW, u080f, uvR31Td, obj, false, 8, null);
                            objDUI85 = obj;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (objDUI85 != null) {
                    return TuplesKt.to(listMutableListOf, AliKj1I.eszJ2B0a(znYtB8l.ivfTYNl(), objDUI85, u080f, znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp()));
                }
            } else {
                if (!LksRT6.ivfTYNl(iEszJ2B0a, mY3jR.eszJ2B0a())) {
                    throw new IllegalStateException("Unknown font type " + u080f);
                }
                HicDZW.MY3jR mY3jRZDWsfFRp = hicDZW.zDWsfFRp(u080f, uvR31Td);
                if (mY3jRZDWsfFRp != null) {
                    if (!HicDZW.MY3jR.ivfTYNl(mY3jRZDWsfFRp.dUI84()) && mY3jRZDWsfFRp.dUI84() != null) {
                        return TuplesKt.to(listMutableListOf, AliKj1I.eszJ2B0a(znYtB8l.ivfTYNl(), mY3jRZDWsfFRp.dUI84(), u080f, znYtB8l.osx7Pl0E(), znYtB8l.zDWsfFRp()));
                    }
                } else if (listMutableListOf == null) {
                    listMutableListOf = CollectionsKt.mutableListOf(u080f);
                } else {
                    listMutableListOf.add(u080f);
                }
            }
        }
        return TuplesKt.to(listMutableListOf, function1.invoke(znYtB8l));
    }
}
