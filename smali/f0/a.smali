###### Class f0.a (f0.a)
.class public Lf0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Lf0/m;

.field public final synthetic e:Landroid/graphics/Typeface;


# direct methods
.method public constructor <init>(Lf0/c;Lf0/m;Landroid/graphics/Typeface;)V
    .registers 4

    .line 1
    iput-object p2, p0, Lf0/a;->d:Lf0/m;

    iput-object p3, p0, Lf0/a;->e:Landroid/graphics/Typeface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 1
    iget-object v0, p0, Lf0/a;->d:Lf0/m;

    iget-object v1, p0, Lf0/a;->e:Landroid/graphics/Typeface;

    check-cast v0, Lb0/d$a;

    .line 2
    iget-object v0, v0, Lb0/d$a;->a:La0/b$a;

    if-eqz v0, :cond_d

    .line 3
    invoke-virtual {v0, v1}, La0/b$a;->e(Landroid/graphics/Typeface;)V

    :cond_d
    return-void
.end method
