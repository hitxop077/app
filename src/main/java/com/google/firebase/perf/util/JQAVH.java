package com.google.firebase.perf.util;

import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static final p094d0.MY3jR eszJ2B0a = p094d0.MY3jR.ivfTYNl();

    public static Trace eszJ2B0a(Trace trace, e0.XbU7b.MY3jR mY3jR) {
        if (mY3jR.zDWsfFRp() > 0) {
            trace.putMetric(AAnYcst.FRAMES_TOTAL.toString(), mY3jR.zDWsfFRp());
        }
        if (mY3jR.eLbhX59K() > 0) {
            trace.putMetric(AAnYcst.FRAMES_SLOW.toString(), mY3jR.eLbhX59K());
        }
        if (mY3jR.aXYSYCVY() > 0) {
            trace.putMetric(AAnYcst.FRAMES_FROZEN.toString(), mY3jR.aXYSYCVY());
        }
        eszJ2B0a.eszJ2B0a("Screen trace: " + trace.osx7Pl0E() + " _fr_tot:" + mY3jR.zDWsfFRp() + " _fr_slo:" + mY3jR.eLbhX59K() + " _fr_fzn:" + mY3jR.aXYSYCVY());
        return trace;
    }
}
