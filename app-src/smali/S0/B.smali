.class public final LS0/B;
.super LS0/J;
.source "SourceFile"


# static fields
.field public static final n:LS0/B;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LS0/B;

    .line 2
    .line 3
    sget-object v1, LS0/e0;->p:LS0/e0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LS0/J;-><init>(LS0/e0;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LS0/B;->n:LS0/B;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, LS0/J;->m:LS0/e0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LS0/e0;
    .locals 1

    .line 1
    iget-object v0, p0, LS0/J;->m:LS0/e0;

    .line 2
    .line 3
    return-object v0
.end method
