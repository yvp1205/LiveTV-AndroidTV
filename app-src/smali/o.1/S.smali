.class public Lo/S;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public e:I

.field public f:I

.field public g:Z

.field public final h:LS0/I;

.field public final i:LS0/I;

.field public final j:I

.field public final k:I

.field public final l:LS0/I;

.field public final m:Lo/Q;

.field public n:LS0/I;

.field public o:I

.field public final p:Ljava/util/HashMap;

.field public final q:Ljava/util/HashSet;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7fffffff

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lo/S;->a:I

    .line 8
    .line 9
    iput v0, p0, Lo/S;->b:I

    .line 10
    .line 11
    iput v0, p0, Lo/S;->c:I

    .line 12
    .line 13
    iput v0, p0, Lo/S;->d:I

    .line 14
    .line 15
    iput v0, p0, Lo/S;->e:I

    .line 16
    .line 17
    iput v0, p0, Lo/S;->f:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    iput-boolean v1, p0, Lo/S;->g:Z

    .line 21
    .line 22
    sget-object v1, LS0/I;->k:LS0/G;

    .line 23
    .line 24
    sget-object v1, LS0/Z;->n:LS0/Z;

    .line 25
    .line 26
    iput-object v1, p0, Lo/S;->h:LS0/I;

    .line 27
    .line 28
    iput-object v1, p0, Lo/S;->i:LS0/I;

    .line 29
    .line 30
    iput v0, p0, Lo/S;->j:I

    .line 31
    .line 32
    iput v0, p0, Lo/S;->k:I

    .line 33
    .line 34
    iput-object v1, p0, Lo/S;->l:LS0/I;

    .line 35
    .line 36
    sget-object v0, Lo/Q;->a:Lo/Q;

    .line 37
    .line 38
    iput-object v0, p0, Lo/S;->m:Lo/Q;

    .line 39
    .line 40
    iput-object v1, p0, Lo/S;->n:LS0/I;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    iput v0, p0, Lo/S;->o:I

    .line 44
    .line 45
    new-instance v0, Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lo/S;->p:Ljava/util/HashMap;

    .line 51
    .line 52
    new-instance v0, Ljava/util/HashSet;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, Lo/S;->q:Ljava/util/HashSet;

    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public a(II)Lo/S;
    .locals 0

    .line 1
    iput p1, p0, Lo/S;->e:I

    .line 2
    .line 3
    iput p2, p0, Lo/S;->f:I

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lo/S;->g:Z

    .line 7
    .line 8
    return-object p0
.end method
