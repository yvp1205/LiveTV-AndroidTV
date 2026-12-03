.class public final LO/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/Spatializer$OnSpatializerStateChangedListener;


# instance fields
.field public final synthetic a:LO/r;


# direct methods
.method public constructor <init>(LO/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/l;->a:LO/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onSpatializerAvailableChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    .line 1
    sget-object p1, LO/r;->i:LS0/Y;

    .line 2
    .line 3
    iget-object p1, p0, LO/l;->a:LO/r;

    .line 4
    .line 5
    invoke-virtual {p1}, LO/r;->c()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSpatializerEnabledChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    .line 1
    sget-object p1, LO/r;->i:LS0/Y;

    .line 2
    .line 3
    iget-object p1, p0, LO/l;->a:LO/r;

    .line 4
    .line 5
    invoke-virtual {p1}, LO/r;->c()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
