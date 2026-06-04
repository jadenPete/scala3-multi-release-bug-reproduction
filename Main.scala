import org.bouncycastle.crypto.CryptoServicesRegistrar
import org.bouncycastle.crypto.fips.FipsDRBG
import org.bouncycastle.crypto.util.BasicEntropySourceProvider
import org.bouncycastle.jcajce.provider.BouncyCastleFipsProvider
import java.security.{SecureRandom, Security}

object Main {
  val random = FipsDRBG.SHA256_HMAC
    .fromEntropySource(new BasicEntropySourceProvider(new SecureRandom(), true))
    .build(null, true)

  CryptoServicesRegistrar.setSecureRandom(random)

  val securityProvider = new BouncyCastleFipsProvider("C:HYBRID;ENABLE{ALL};", random)

  Security.addProvider(securityProvider)
}
