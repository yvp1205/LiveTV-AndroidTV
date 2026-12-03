.class public final LH0/g;
.super La/a;
.source "SourceFile"


# instance fields
.field public final o:Ljava/lang/Object;

.field public final p:I

.field public final q:LH0/a;


# direct methods
.method public constructor <init>(Ljava/lang/Object;ILH0/a;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, LE1/h;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "verificationMode"

    .line 7
    .line 8
    invoke-static {v0, p2}, LB/z;->n(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LH0/g;->o:Ljava/lang/Object;

    .line 15
    .line 16
    iput p2, p0, LH0/g;->p:I

    .line 17
    .line 18
    iput-object p3, p0, LH0/g;->q:LH0/a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final N(Ljava/lang/String;LD1/l;)La/a;
    .locals 3

    .line 1
    iget-object v0, p0, LH0/g;->o:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p2, v0}, LD1/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p2, LH0/f;

    .line 17
    .line 18
    iget-object v1, p0, LH0/g;->q:LH0/a;

    .line 19
    .line 20
    iget v2, p0, LH0/g;->p:I

    .line 21
    .line 22
    invoke-direct {p2, v0, p1, v1, v2}, LH0/f;-><init>(Ljava/lang/Object;Ljava/lang/String;LH0/a;I)V

    .line 23
    .line 24
    .line 25
    return-object p2
.end method

.method public final l()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LH0/g;->o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
