###### Class com.google.android.material.navigation.a (com.google.android.material.navigation.a)
.class public Lcom/google/android/material/navigation/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/e$a;


# instance fields
.field public final synthetic d:Lcom/google/android/material/navigation/NavigationView;


# direct methods
.method public constructor <init>(Lcom/google/android/material/navigation/NavigationView;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/a;->d:Lcom/google/android/material/navigation/NavigationView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/appcompat/view/menu/e;)V
    .registers 2

    return-void
.end method

.method public b(Landroidx/appcompat/view/menu/e;Landroid/view/MenuItem;)Z
    .registers 3

    .line 1
    iget-object p1, p0, Lcom/google/android/material/navigation/a;->d:Lcom/google/android/material/navigation/NavigationView;

    iget-object p1, p1, Lcom/google/android/material/navigation/NavigationView;->k:Lcom/google/android/material/navigation/NavigationView$a;

    if-eqz p1, :cond_14

    check-cast p1, Le3/s;

    iget-object p1, p1, Le3/s;->b:Ljava/lang/Object;

    check-cast p1, Lxyz/aethersx2/android/MainActivity;

    invoke-static {p1, p2}, Lxyz/aethersx2/android/MainActivity;->u(Lxyz/aethersx2/android/MainActivity;Landroid/view/MenuItem;)Z

    move-result p1

    if-eqz p1, :cond_14

    const/4 p1, 0x1

    goto :goto_15

    :cond_14
    const/4 p1, 0x0

    :goto_15
    return p1
.end method
