.class public final synthetic Ln0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR0/d;
.implements Ls/q;


# instance fields
.field public final synthetic j:Ln0/k;


# direct methods
.method public synthetic constructor <init>(Ln0/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln0/h;->j:Ln0/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(JLr/o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/h;->j:Ln0/k;

    .line 2
    .line 3
    iget-object v0, v0, Ln0/k;->K:[LT/I;

    .line 4
    .line 5
    invoke-static {p1, p2, p3, v0}, LT/b;->f(JLr/o;[LT/I;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ln0/r;

    iget-object v0, p0, Ln0/h;->j:Ln0/k;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p1
.end method
