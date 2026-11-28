package com.google.android.material.search;

import android.animation.Animator;
import android.view.View;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public Animator ivfTYNl;
    public Animator zDWsfFRp;
    public final Set eszJ2B0a = new LinkedHashSet();
    public final Set aXYSYCVY = new LinkedHashSet();
    public final Set eLbhX59K = new LinkedHashSet();
    public boolean osx7Pl0E = true;
    public Animator dUI84 = null;

    public void aXYSYCVY(SearchBar searchBar) {
        Animator animator = this.zDWsfFRp;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.ivfTYNl;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView != null) {
            centerView.setAlpha(0.0f);
        }
    }

    public void eszJ2B0a(boolean z10) {
        this.osx7Pl0E = z10;
    }
}
