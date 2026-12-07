###### Class com.google.android.material.datepicker.k (com.google.android.material.datepicker.k)
.class public Lcom/google/android/material/datepicker/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:Lcom/google/android/material/datepicker/g;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/g;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/k;->d:Lcom/google/android/material/datepicker/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 5

    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/k;->d:Lcom/google/android/material/datepicker/g;

    .line 2
    iget v0, p1, Lcom/google/android/material/datepicker/g;->c0:I

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-ne v0, v2, :cond_c

    .line 3
    invoke-virtual {p1, v1}, Lcom/google/android/material/datepicker/g;->v0(I)V

    goto :goto_11

    :cond_c
    if-ne v0, v1, :cond_11

    .line 4
    invoke-virtual {p1, v2}, Lcom/google/android/material/datepicker/g;->v0(I)V

    :cond_11
    :goto_11
    return-void
.end method
