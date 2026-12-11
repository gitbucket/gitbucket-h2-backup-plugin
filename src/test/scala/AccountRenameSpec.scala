import gitbucket.core.plugin.AccountHookV2
import org.scalatest.funsuite.AnyFunSuite

class AccountRenameSpec extends AnyFunSuite {

  private val plugin = new Plugin()

  test("all account hooks of the plugin support renaming accounts") {
    assert(plugin.accountHooks.nonEmpty)
    assert(plugin.accountHooks.forall(_.isInstanceOf[AccountHookV2]))
  }

  test("renaming an account needs no database access") {
    // The plugin keeps no data by user name, so its hook must not touch the session
    plugin.accountHooks.foreach {
      case hook: AccountHookV2 => hook.renamed(1L, "alice", "alice2")(null)
      case _                   => ()
    }
  }
}
