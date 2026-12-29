
/* global $$, Server, Utils, Router */

'use strict';

(function () {

    //  The form must never submit itself (the code below handles it).  Done here rather than
    //  with an inline onsubmit= attribute, which the Content-Security-Policy blocks.
    document.getElementById('email').form.addEventListener('submit', e => e.preventDefault());

    const WS = 'services/PasswordResetService';

    async function sendCode() {
        if ($$('email').isError('Email'))
            return;
        const email = $$('email').getValue().trim().toLowerCase();
        const res = await Server.call(WS, 'requestReset', {email: email});
        if (res._Success) {
            // The server always reports success (it never reveals whether the
            // account exists), so the message is deliberately conditional.
            $$('sent-msg').setValue('If an account exists for that email, a code has been sent. ' +
                'Go to the sign-in page and enter that code in place of your password.');
            $$('send-code').disable();
        }
    }

    $$('send-code').onclick(sendCode);
    $$('email').onEnter(sendCode);
    $$('to-login').onclick(function () {
        Router.go('/login');
    });

    $$('email').focus();

})();
