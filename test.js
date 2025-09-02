import http from 'k6/http';

export const options = {
  discardResponseBodies: true,
  scenarios: {
    contacts: {
      executor: 'constant-vus',
      vus: 5000,
      duration: '180s',
    },
  },
};
  export default function () {
    http.get(`http://localhost:8080/}`);
  }
  

