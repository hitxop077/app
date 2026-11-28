package com.google.android.gms.internal.time;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class B7egvu {
    public static Task eszJ2B0a(Task task) {
        if (!task.rJCQt16()) {
            throw new IllegalArgumentException("Task is not complete:".concat(String.valueOf(task)));
        }
        if (task.jAM6dcNA()) {
            throw new IllegalArgumentException("Task is successful:".concat(String.valueOf(task)));
        }
        if (task.mTWLV()) {
            return a4dh7ol.Lx1jI.zDWsfFRp();
        }
        Exception excUTIfLNK0 = task.uTIfLNK0();
        return excUTIfLNK0 != null ? a4dh7ol.Lx1jI.ivfTYNl(excUTIfLNK0) : a4dh7ol.Lx1jI.ivfTYNl(new IllegalStateException("Task was not successful or canceled, but exception is null"));
    }
}
