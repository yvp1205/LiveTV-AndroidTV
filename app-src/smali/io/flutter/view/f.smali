.class public abstract Lio/flutter/view/f;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final synthetic b:Lio/flutter/view/n;


# direct methods
.method public constructor <init>(Lio/flutter/view/n;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/flutter/view/f;->b:Lio/flutter/view/n;

    .line 2
    .line 3
    new-instance p1, Landroid/os/Handler;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    iput p2, p0, Lio/flutter/view/f;->a:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public final onChange(Z)V
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, v0}, Lio/flutter/view/f;->onChange(ZLandroid/net/Uri;)V

    return-void
.end method

.method public final onChange(ZLandroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lio/flutter/view/f;->b:Lio/flutter/view/n;

    iget-boolean p2, p1, Lio/flutter/view/n;->u:Z

    if-eqz p2, :cond_0

    return-void

    .line 2
    :cond_0
    iget p2, p0, Lio/flutter/view/f;->a:I

    invoke-virtual {p0}, Lio/flutter/view/f;->a()Z

    move-result v0

    .line 3
    invoke-virtual {p1, p2, v0}, Lio/flutter/view/n;->n(IZ)V

    return-void
.end method
